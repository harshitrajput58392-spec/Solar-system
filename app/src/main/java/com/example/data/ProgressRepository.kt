package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.astroDataStore: DataStore<Preferences> by preferencesDataStore(name = "astrokids_progress")

class ProgressRepository(private val context: Context) {

    private object Keys {
        val DISCOVERED_PLANETS = stringSetPreferencesKey("discovered_planets")
        val LISTENED_FACTS = stringSetPreferencesKey("listened_facts")
        val EARNED_STARS = intPreferencesKey("earned_stars")
        val QUIZ_BEST_SCORE = intPreferencesKey("quiz_best_score")
        val QUIZZES_COMPLETED = intPreferencesKey("quizzes_completed")
        val VOICE_CHANGES = intPreferencesKey("voice_changes")
        val VOICE_PRESET = stringPreferencesKey("voice_preset")
        val SPEECH_SPEED = stringPreferencesKey("speech_speed")
        val AUTO_READ = booleanPreferencesKey("auto_read")
        val DEVICE_VOICE_NAME = stringPreferencesKey("device_voice_name")
    }

    val progressFlow: Flow<AppProgress> = context.astroDataStore.data
        .catch { e ->
            if (e is IOException) {
                emit(androidx.datastore.preferences.core.emptyPreferences())
            } else {
                throw e
            }
        }
        .map { prefs ->
            AppProgress(
                discoveredPlanetIds = prefs[Keys.DISCOVERED_PLANETS] ?: emptySet(),
                listenedFactIds = prefs[Keys.LISTENED_FACTS] ?: emptySet(),
                earnedStars = prefs[Keys.EARNED_STARS] ?: 0,
                quizBestScore = prefs[Keys.QUIZ_BEST_SCORE] ?: 0,
                quizzesCompleted = prefs[Keys.QUIZZES_COMPLETED] ?: 0,
                voiceChangesCount = prefs[Keys.VOICE_CHANGES] ?: 0,
                selectedVoicePreset = VoicePreset.fromId(prefs[Keys.VOICE_PRESET]),
                selectedSpeed = SpeechSpeed.fromId(prefs[Keys.SPEECH_SPEED]),
                autoReadEnabled = prefs[Keys.AUTO_READ] ?: true,
                selectedDeviceVoiceName = prefs[Keys.DEVICE_VOICE_NAME] ?: ""
            )
        }

    suspend fun markPlanetDiscovered(planetId: String): Boolean {
        var newlyAdded = false
        context.astroDataStore.edit { prefs ->
            val current = prefs[Keys.DISCOVERED_PLANETS] ?: emptySet()
            if (planetId !in current) {
                newlyAdded = true
                prefs[Keys.DISCOVERED_PLANETS] = current + planetId
                prefs[Keys.EARNED_STARS] = (prefs[Keys.EARNED_STARS] ?: 0) + 3
            }
        }
        return newlyAdded
    }

    suspend fun markFactListened(factId: String) {
        context.astroDataStore.edit { prefs ->
            val current = prefs[Keys.LISTENED_FACTS] ?: emptySet()
            if (factId !in current) {
                prefs[Keys.LISTENED_FACTS] = current + factId
                prefs[Keys.EARNED_STARS] = (prefs[Keys.EARNED_STARS] ?: 0) + 1
            }
        }
    }

    suspend fun recordQuizFinished(score: Int) {
        context.astroDataStore.edit { prefs ->
            val previousBest = prefs[Keys.QUIZ_BEST_SCORE] ?: 0
            if (score > previousBest) {
                prefs[Keys.QUIZ_BEST_SCORE] = score
            }
            prefs[Keys.QUIZZES_COMPLETED] = (prefs[Keys.QUIZZES_COMPLETED] ?: 0) + 1
            prefs[Keys.EARNED_STARS] = (prefs[Keys.EARNED_STARS] ?: 0) + (score * 2)
        }
    }

    suspend fun setVoicePreset(preset: VoicePreset) {
        context.astroDataStore.edit { prefs ->
            val old = prefs[Keys.VOICE_PRESET]
            prefs[Keys.VOICE_PRESET] = preset.id
            if (old != preset.id) {
                prefs[Keys.VOICE_CHANGES] = (prefs[Keys.VOICE_CHANGES] ?: 0) + 1
            }
        }
    }

    suspend fun setSpeechSpeed(speed: SpeechSpeed) {
        context.astroDataStore.edit { prefs ->
            prefs[Keys.SPEECH_SPEED] = speed.id
        }
    }

    suspend fun setAutoRead(enabled: Boolean) {
        context.astroDataStore.edit { prefs ->
            prefs[Keys.AUTO_READ] = enabled
        }
    }

    suspend fun setDeviceVoiceName(voiceName: String) {
        context.astroDataStore.edit { prefs ->
            prefs[Keys.DEVICE_VOICE_NAME] = voiceName
        }
    }

    suspend fun resetProgress() {
        context.astroDataStore.edit { prefs ->
            prefs.remove(Keys.DISCOVERED_PLANETS)
            prefs.remove(Keys.LISTENED_FACTS)
            prefs.remove(Keys.EARNED_STARS)
            prefs.remove(Keys.QUIZ_BEST_SCORE)
            prefs.remove(Keys.QUIZZES_COMPLETED)
            prefs.remove(Keys.VOICE_CHANGES)
        }
    }
}
