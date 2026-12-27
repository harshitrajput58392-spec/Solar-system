package com.example.data

import androidx.compose.ui.graphics.Color

enum class BodyType(val label: String) {
    STAR("Yellow Dwarf Star"),
    ROCKY("Rocky Planet"),
    GAS_GIANT("Gas Giant"),
    ICE_GIANT("Ice Giant")
}

data class FunFact(
    val id: String,
    val title: String,
    val text: String,
    val spokenText: String
)

data class PlanetStat(
    val label: String,
    val value: String,
    val spokenText: String
)

data class CelestialBody(
    val id: String,
    val orderLabel: String,
    val orderIndex: Int,
    val name: String,
    val nickname: String,
    val type: BodyType,
    val accentColor: Color,
    val secondaryColor: Color,
    val glowColor: Color,
    val earthSizeRatio: Float, // Visual diameter comparison relative to Earth (clamped nicely in UI)
    val earthSizeLabel: String,
    val moonsCount: String,
    val temperature: String,
    val dayLength: String,
    val distanceFromSun: String,
    val helloLine: String,
    val quickTeaser: String,
    val storyParagraphs: List<String>,
    val funFacts: List<FunFact>,
    val orbitRadiusFraction: Float,
    val orbitSpeedFactor: Float,
    val orbitDotSizeDp: Float,
    val initialAngleDeg: Float
) {
    val stats: List<PlanetStat>
        get() = listOf(
            PlanetStat("Type", type.label, "$name is a ${type.label}."),
            PlanetStat("Moons", moonsCount, "$name has $moonsCount."),
            PlanetStat("Weather", temperature, "The temperature on $name is about $temperature."),
            PlanetStat("Day Length", dayLength, "One day on $name lasts $dayLength."),
            PlanetStat("From the Sun", distanceFromSun, "$name is $distanceFromSun.")
        )
}

enum class VoicePreset(
    val id: String,
    val title: String,
    val subtitle: String,
    val pitch: Float,
    val rateFactor: Float,
    val sampleLine: String
) {
    CAPTAIN_NOVA(
        id = "captain_nova",
        title = "Captain Nova",
        subtitle = "Warm & cheerful guide",
        pitch = 1.06f,
        rateFactor = 0.94f,
        sampleLine = "Hello space explorer! I'm Captain Nova. Let's blast off and meet every planet!"
    ),
    ZIPPY_ALIEN(
        id = "zippy_alien",
        title = "Zippy Alien",
        subtitle = "Playful squeaky buddy",
        pitch = 1.48f,
        rateFactor = 1.08f,
        sampleLine = "Beep boop zing! I'm Zippy from Star Town! Ready to hear wild planet secrets?"
    ),
    ROBO_BYTE(
        id = "robo_byte",
        title = "Robo-Byte",
        subtitle = "Cool steady space bot",
        pitch = 0.72f,
        rateFactor = 0.88f,
        sampleLine = "Greetings astronaut. Robo-Byte online. Solar system facts loaded and ready."
    ),
    SLEEPY_STAR(
        id = "sleepy_star",
        title = "Sleepy Star",
        subtitle = "Calm bedtime teller",
        pitch = 0.90f,
        rateFactor = 0.78f,
        sampleLine = "Twinkle softly, little explorer. Let's drift gently past Saturn's quiet icy rings."
    );

    companion object {
        fun fromId(id: String?): VoicePreset = entries.firstOrNull { it.id == id } ?: CAPTAIN_NOVA
    }
}

enum class SpeechSpeed(val id: String, val label: String, val multiplier: Float) {
    SLOW("slow", "Slow", 0.80f),
    NORMAL("normal", "Normal", 1.00f),
    FAST("fast", "Fast", 1.22f);

    companion object {
        fun fromId(id: String?): SpeechSpeed = entries.firstOrNull { it.id == id } ?: NORMAL
    }
}

enum class QuizTopic(val id: String, val label: String) {
    ALL("all", "All Mix"),
    WHO_AM_I("who", "Who Am I?"),
    WILD_FACTS("facts", "Wild Facts")
}

data class QuizOption(
    val id: String,
    val label: String,
    val planetId: String? = null
)

data class QuizQuestion(
    val id: String,
    val topic: QuizTopic,
    val prompt: String,
    val spokenPrompt: String,
    val options: List<QuizOption>,
    val correctOptionId: String,
    val celebrationText: String,
    val gentleHintText: String
)

data class ExplorerBadge(
    val id: String,
    val title: String,
    val description: String,
    val accentColor: Color,
    val unlocked: Boolean
)

data class AppProgress(
    val discoveredPlanetIds: Set<String> = emptySet(),
    val listenedFactIds: Set<String> = emptySet(),
    val earnedStars: Int = 0,
    val quizBestScore: Int = 0,
    val quizzesCompleted: Int = 0,
    val voiceChangesCount: Int = 0,
    val selectedVoicePreset: VoicePreset = VoicePreset.CAPTAIN_NOVA,
    val selectedSpeed: SpeechSpeed = SpeechSpeed.NORMAL,
    val autoReadEnabled: Boolean = true,
    val selectedDeviceVoiceName: String = ""
) {
    val rankTitle: String
        get() = when {
            earnedStars >= 40 && discoveredPlanetIds.size >= 9 -> "Galaxy Master"
            earnedStars >= 25 || discoveredPlanetIds.size >= 7 -> "Orbit Captain"
            earnedStars >= 10 || discoveredPlanetIds.size >= 4 -> "Star Scout"
            else -> "Space Cadet"
        }

    val nextRankStars: Int
        get() = when {
            earnedStars >= 40 -> 50
            earnedStars >= 25 -> 40
            earnedStars >= 10 -> 25
            else -> 10
        }
}
