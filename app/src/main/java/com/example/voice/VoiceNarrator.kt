package com.example.voice

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.util.Log
import com.example.data.SpeechSpeed
import com.example.data.VoicePreset
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

data class DeviceVoiceOption(
    val name: String,
    val displayLabel: String,
    val localeLabel: String
)

data class VoiceUiState(
    val isReady: Boolean = false,
    val isUnavailable: Boolean = false,
    val isSpeaking: Boolean = false,
    val activeTag: String? = null,
    val currentText: String = "",
    val availableVoices: List<DeviceVoiceOption> = emptyList()
)

class VoiceNarrator(context: Context) {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private val _state = MutableStateFlow(VoiceUiState())
    val state: StateFlow<VoiceUiState> = _state.asStateFlow()

    private var tts: TextToSpeech? = null
    private var voicePreset: VoicePreset = VoicePreset.CAPTAIN_NOVA
    private var speechSpeed: SpeechSpeed = SpeechSpeed.NORMAL
    private var preferredDeviceVoiceName: String = ""
    private var fallbackHighlightJob: Job? = null

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    configureInitializedTts()
                } else {
                    Log.w(TAG, "TextToSpeech init failed with status=$status")
                    _state.update { it.copy(isReady = false, isUnavailable = true) }
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Unable to create TextToSpeech engine", e)
            _state.update { it.copy(isReady = false, isUnavailable = true) }
        }
    }

    private fun configureInitializedTts() {
        val engine = tts ?: return
        val langResult = engine.setLanguage(Locale.US)
        if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            engine.setLanguage(Locale.getDefault())
        }

        val voiceOptions = runCatching {
            engine.voices
                ?.filter { it.locale.language == Locale.ENGLISH.language && !it.isNetworkConnectionRequired }
                ?.sortedBy { it.name }
                ?.take(8)
                ?.mapIndexed { index, voice ->
                    val region = voice.locale.displayCountry.ifBlank { voice.locale.displayLanguage }
                    DeviceVoiceOption(
                        name = voice.name,
                        displayLabel = "Voice ${index + 1} (${region})",
                        localeLabel = voice.name
                    )
                }
                .orEmpty()
        }.getOrDefault(emptyList())

        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                scope.launch {
                    val tag = utteranceId?.substringBefore("::")
                    _state.update { it.copy(isSpeaking = true, activeTag = tag) }
                }
            }

            override fun onDone(utteranceId: String?) {
                scope.launch {
                    if (utteranceId?.endsWith("::LAST") == true || utteranceId?.contains("::") == false) {
                        _state.update { it.copy(isSpeaking = false, activeTag = null, currentText = "") }
                    }
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                scope.launch {
                    _state.update { it.copy(isSpeaking = false, activeTag = null, currentText = "") }
                }
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                scope.launch {
                    _state.update { it.copy(isSpeaking = false, activeTag = null, currentText = "") }
                }
            }
        })

        _state.update {
            it.copy(
                isReady = true,
                isUnavailable = false,
                availableVoices = voiceOptions
            )
        }
        applyVoiceSettings()
    }

    fun updateSettings(preset: VoicePreset, speed: SpeechSpeed, deviceVoiceName: String) {
        voicePreset = preset
        speechSpeed = speed
        preferredDeviceVoiceName = deviceVoiceName
        if (_state.value.isReady) {
            applyVoiceSettings()
        }
    }

    private fun applyVoiceSettings() {
        val engine = tts ?: return
        runCatching {
            engine.setPitch(voicePreset.pitch.coerceIn(0.6f, 1.8f))
            engine.setSpeechRate((voicePreset.rateFactor * speechSpeed.multiplier).coerceIn(0.55f, 1.8f))
            if (preferredDeviceVoiceName.isNotBlank()) {
                val match: Voice? = engine.voices?.firstOrNull { it.name == preferredDeviceVoiceName }
                if (match != null) {
                    engine.voice = match
                }
            }
        }.onFailure {
            Log.w(TAG, "Failed applying voice settings", it)
        }
    }

    fun speak(text: String, tag: String = "single") {
        if (text.isBlank()) return
        speakSequence(listOf(tag to text))
    }

    /**
     * Speaks multiple tagged segments in order so the UI can glow/highlight the active card or paragraph.
     */
    fun speakSequence(segments: List<Pair<String, String>>) {
        if (segments.isEmpty()) return
        fallbackHighlightJob?.cancel()

        val engine = tts
        if (engine != null && _state.value.isReady) {
            applyVoiceSettings()
            runCatching {
                engine.stop()
                segments.forEachIndexed { index, (tag, text) ->
                    val isLast = index == segments.lastIndex
                    val id = if (isLast) "$tag::LAST" else "$tag::$index"
                    val mode = if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
                    val params = Bundle()
                    engine.speak(text, mode, params, id)
                }
                _state.update {
                    it.copy(
                        isSpeaking = true,
                        activeTag = segments.first().first,
                        currentText = segments.first().second
                    )
                }
                return
            }.onFailure {
                Log.w(TAG, "TTS speak failed, falling back to visual timing", it)
            }
        }

        // Visual-only fallback highlight loop when TTS engine isn't present (e.g. headless emulators)
        fallbackHighlightJob = scope.launch {
            for ((tag, text) in segments) {
                _state.update { it.copy(isSpeaking = true, activeTag = tag, currentText = text) }
                val estimatedMs = (text.length * 48L / speechSpeed.multiplier).toLong().coerceIn(1300L, 4800L)
                delay(estimatedMs)
            }
            _state.update { it.copy(isSpeaking = false, activeTag = null, currentText = "") }
        }
    }

    fun stop() {
        fallbackHighlightJob?.cancel()
        runCatching { tts?.stop() }
        _state.update { it.copy(isSpeaking = false, activeTag = null, currentText = "") }
    }

    fun playHappyChime() {
        scope.launch(Dispatchers.Default) {
            runCatching {
                val generator = ToneGenerator(AudioManager.STREAM_MUSIC, 38)
                generator.startTone(ToneGenerator.TONE_PROP_BEEP2, 130)
                delay(180)
                generator.release()
            }
        }
    }

    fun playGentleBoop() {
        scope.launch(Dispatchers.Default) {
            runCatching {
                val generator = ToneGenerator(AudioManager.STREAM_MUSIC, 26)
                generator.startTone(ToneGenerator.TONE_PROP_ACK, 90)
                delay(120)
                generator.release()
            }
        }
    }

    fun release() {
        fallbackHighlightJob?.cancel()
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
        tts = null
        scope.cancel()
    }

    companion object {
        private const val TAG = "VoiceNarrator"
    }
}
