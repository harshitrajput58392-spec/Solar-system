package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppProgress
import com.example.data.CelestialBody
import com.example.data.FunFact
import com.example.data.PlanetStat
import com.example.data.ProgressRepository
import com.example.data.QuizOption
import com.example.data.QuizQuestion
import com.example.data.QuizTopic
import com.example.data.SolarSystemCatalog
import com.example.data.SpeechSpeed
import com.example.data.VoicePreset
import com.example.voice.VoiceNarrator
import com.example.voice.VoiceUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizSessionState(
    val topic: QuizTopic = QuizTopic.ALL,
    val isActive: Boolean = false,
    val isFinished: Boolean = false,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOptionId: String? = null,
    val isAnswerCorrect: Boolean? = null,
    val score: Int = 0,
    val currentStreak: Int = 0,
    val feedbackText: String = ""
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)
}

class AstroKidsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProgressRepository(application.applicationContext)
    val narrator = VoiceNarrator(application.applicationContext)

    private val _progress = MutableStateFlow(AppProgress())
    val progress: StateFlow<AppProgress> = _progress.asStateFlow()

    val voiceState: StateFlow<VoiceUiState> = narrator.state

    private val _newlyDiscoveredPlanetId = MutableStateFlow<String?>(null)
    val newlyDiscoveredPlanetId: StateFlow<String?> = _newlyDiscoveredPlanetId.asStateFlow()

    private val _quizState = MutableStateFlow(QuizSessionState())
    val quizState: StateFlow<QuizSessionState> = _quizState.asStateFlow()

    val allBodies: List<CelestialBody> = SolarSystemCatalog.bodies

    init {
        viewModelScope.launch {
            repository.progressFlow.collect { loaded ->
                _progress.value = loaded
                narrator.updateSettings(
                    preset = loaded.selectedVoicePreset,
                    speed = loaded.selectedSpeed,
                    deviceVoiceName = loaded.selectedDeviceVoiceName
                )
            }
        }
    }

    fun speakWelcome() {
        val current = _progress.value
        val discovered = current.discoveredPlanetIds.size
        val line = if (discovered == 0) {
            "Welcome to AstroKids! I'm ${current.selectedVoicePreset.title}. Tap any glowing planet to hear its secret story!"
        } else {
            "Welcome back, ${current.rankTitle}! You have found $discovered out of 9 worlds. Which planet shall we visit next?"
        }
        narrator.speak(line, tag = "welcome")
    }

    fun speakQuickPreview(body: CelestialBody) {
        narrator.speak("${body.name}! ${body.quickTeaser}", tag = "card_${body.id}")
    }

    fun speakPlanetHello(body: CelestialBody) {
        narrator.playHappyChime()
        narrator.speak(body.helloLine, tag = "hello_${body.id}")
    }

    fun speakPlanetStory(body: CelestialBody) {
        val segments = mutableListOf<Pair<String, String>>()
        segments += ("hello_${body.id}" to "${body.name}, ${body.nickname}.")
        body.storyParagraphs.forEachIndexed { index, paragraph ->
            segments += ("story_${body.id}_$index" to paragraph)
        }
        narrator.speakSequence(segments)
    }

    fun speakSingleStoryParagraph(body: CelestialBody, index: Int) {
        val text = body.storyParagraphs.getOrNull(index) ?: return
        narrator.speak(text, tag = "story_${body.id}_$index")
    }

    fun speakFact(fact: FunFact) {
        narrator.speak(fact.spokenText, tag = "fact_${fact.id}")
        viewModelScope.launch {
            repository.markFactListened(fact.id)
        }
    }

    fun speakAllFacts(body: CelestialBody) {
        val segments = body.funFacts.map { fact -> "fact_${fact.id}" to fact.spokenText }
        narrator.speakSequence(segments)
        viewModelScope.launch {
            body.funFacts.forEach { repository.markFactListened(it.id) }
        }
    }

    fun speakStat(stat: PlanetStat, bodyId: String, index: Int) {
        narrator.speak(stat.spokenText, tag = "stat_${bodyId}_$index")
    }

    fun onPlanetOpened(body: CelestialBody) {
        viewModelScope.launch {
            val isNew = repository.markPlanetDiscovered(body.id)
            if (isNew) {
                _newlyDiscoveredPlanetId.value = body.id
                narrator.playHappyChime()
            }
            if (_progress.value.autoReadEnabled) {
                if (isNew) {
                    narrator.speakSequence(
                        listOf(
                            "hello_${body.id}" to "Yay! You discovered ${body.name}! ${body.helloLine}"
                        )
                    )
                } else {
                    narrator.speak(body.helloLine, tag = "hello_${body.id}")
                }
            }
        }
    }

    fun clearDiscoveryBanner() {
        _newlyDiscoveredPlanetId.value = null
    }

    fun stopSpeaking() {
        narrator.stop()
    }

    fun selectVoicePreset(preset: VoicePreset, speakSample: Boolean = true) {
        viewModelScope.launch {
            repository.setVoicePreset(preset)
            narrator.updateSettings(preset, _progress.value.selectedSpeed, _progress.value.selectedDeviceVoiceName)
            if (speakSample) {
                narrator.speak(preset.sampleLine, tag = "preset_${preset.id}")
            }
        }
    }

    fun cycleVoicePreset() {
        val entries = VoicePreset.entries
        val nextIndex = (entries.indexOf(_progress.value.selectedVoicePreset) + 1) % entries.size
        selectVoicePreset(entries[nextIndex], speakSample = true)
    }

    fun selectSpeed(speed: SpeechSpeed) {
        viewModelScope.launch {
            repository.setSpeechSpeed(speed)
            narrator.updateSettings(_progress.value.selectedVoicePreset, speed, _progress.value.selectedDeviceVoiceName)
            narrator.speak("Reading speed set to ${speed.label}!", tag = "speed_${speed.id}")
        }
    }

    fun toggleAutoRead(enabled: Boolean) {
        viewModelScope.launch {
            repository.setAutoRead(enabled)
        }
    }

    fun selectDeviceVoice(voiceName: String) {
        viewModelScope.launch {
            repository.setDeviceVoiceName(voiceName)
            narrator.updateSettings(_progress.value.selectedVoicePreset, _progress.value.selectedSpeed, voiceName)
            narrator.speak("Hi! This is how my voice sounds now!", tag = "device_voice")
        }
    }

    fun testCurrentVoice() {
        val preset = _progress.value.selectedVoicePreset
        narrator.speak(preset.sampleLine, tag = "test_voice")
    }

    fun selectQuizTopic(topic: QuizTopic) {
        _quizState.update { it.copy(topic = topic) }
    }

    fun startQuiz(topic: QuizTopic = _quizState.value.topic) {
        val filtered = when (topic) {
            QuizTopic.ALL -> SolarSystemCatalog.quizQuestions
            QuizTopic.WHO_AM_I -> SolarSystemCatalog.quizQuestions.filter { it.topic == QuizTopic.WHO_AM_I }
            QuizTopic.WILD_FACTS -> SolarSystemCatalog.quizQuestions.filter { it.topic == QuizTopic.WILD_FACTS }
        }
        val roundQuestions = filtered.shuffled().take(5).map { q ->
            q.copy(options = q.options.shuffled())
        }
        _quizState.value = QuizSessionState(
            topic = topic,
            isActive = true,
            isFinished = false,
            questions = roundQuestions,
            currentIndex = 0
        )
        roundQuestions.firstOrNull()?.let { first ->
            narrator.speak("Question 1! ${first.spokenPrompt}", tag = "quiz_${first.id}")
        }
    }

    fun repeatQuizQuestion() {
        val q = _quizState.value.currentQuestion ?: return
        narrator.speak(q.spokenPrompt, tag = "quiz_${q.id}")
    }

    fun submitQuizAnswer(option: QuizOption) {
        val state = _quizState.value
        val question = state.currentQuestion ?: return
        if (state.selectedOptionId != null) return

        val correct = option.id == question.correctOptionId
        if (correct) {
            narrator.playHappyChime()
            narrator.speak(question.celebrationText, tag = "quiz_feedback")
        } else {
            narrator.playGentleBoop()
            narrator.speak(question.gentleHintText, tag = "quiz_feedback")
        }

        _quizState.update {
            it.copy(
                selectedOptionId = option.id,
                isAnswerCorrect = correct,
                score = if (correct) it.score + 1 else it.score,
                currentStreak = if (correct) it.currentStreak + 1 else 0,
                feedbackText = if (correct) question.celebrationText else question.gentleHintText
            )
        }
    }

    fun nextQuizQuestion() {
        val state = _quizState.value
        val nextIdx = state.currentIndex + 1
        if (nextIdx >= state.questions.size) {
            val finalScore = state.score
            _quizState.update {
                it.copy(isActive = false, isFinished = true, selectedOptionId = null, isAnswerCorrect = null)
            }
            viewModelScope.launch {
                repository.recordQuizFinished(finalScore)
            }
            val cheer = when {
                finalScore == state.questions.size -> "Blast-off brilliant! You got every single question right and earned ${finalScore * 2} bonus stars!"
                finalScore >= 3 -> "Super awesome job! You scored $finalScore out of ${state.questions.size} and earned ${finalScore * 2} bonus stars!"
                else -> "Great exploring! You scored $finalScore out of ${state.questions.size}. Want to play again?"
            }
            narrator.playHappyChime()
            narrator.speak(cheer, tag = "quiz_done")
        } else {
            val nextQuestion = state.questions[nextIdx]
            _quizState.update {
                it.copy(
                    currentIndex = nextIdx,
                    selectedOptionId = null,
                    isAnswerCorrect = null,
                    feedbackText = ""
                )
            }
            narrator.speak("Question ${nextIdx + 1}! ${nextQuestion.spokenPrompt}", tag = "quiz_${nextQuestion.id}")
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetProgress()
            narrator.speak("Fresh mission ready! Let's explore the solar system again!", tag = "reset")
        }
    }

    override fun onCleared() {
        super.onCleared()
        narrator.release()
    }
}
