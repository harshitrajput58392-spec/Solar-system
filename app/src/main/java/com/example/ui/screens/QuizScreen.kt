package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AppProgress
import com.example.data.QuizOption
import com.example.data.QuizTopic
import com.example.ui.QuizSessionState
import com.example.ui.components.CosmicGlassCard
import com.example.ui.components.CosmicPillBadge
import com.example.ui.components.CosmicStarfieldBackground
import com.example.ui.components.PlanetIllustration
import com.example.ui.components.VoiceWaveformIndicator
import com.example.ui.theme.CosmicCard
import com.example.ui.theme.CosmicCardElevated
import com.example.ui.theme.CosmicNight
import com.example.ui.theme.CosmicOutline
import com.example.ui.theme.CreamText
import com.example.ui.theme.GentleErrorCoral
import com.example.ui.theme.MistText
import com.example.ui.theme.NebulaMint
import com.example.ui.theme.SolarCoral
import com.example.ui.theme.StarlightGold
import com.example.ui.theme.StarlightGoldDark
import com.example.ui.theme.SuccessMint
import com.example.voice.VoiceUiState

@Composable
fun QuizScreen(
    quizState: QuizSessionState,
    progress: AppProgress,
    voiceState: VoiceUiState,
    onTopicSelected: (QuizTopic) -> Unit,
    onStartQuiz: (QuizTopic) -> Unit,
    onRepeatQuestion: () -> Unit,
    onSelectOption: (QuizOption) -> Unit,
    onNextQuestion: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        CosmicStarfieldBackground(tintColor = SolarCoral)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 112.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            when {
                quizState.isActive && quizState.currentQuestion != null -> {
                    ActiveQuizView(
                        quizState = quizState,
                        voiceState = voiceState,
                        onRepeatQuestion = onRepeatQuestion,
                        onSelectOption = onSelectOption,
                        onNextQuestion = onNextQuestion
                    )
                }
                quizState.isFinished -> {
                    QuizFinishedView(
                        score = quizState.score,
                        total = quizState.questions.size,
                        bestScore = progress.quizBestScore,
                        onPlayAgain = { onStartQuiz(quizState.topic) }
                    )
                }
                else -> {
                    QuizLobbyView(
                        selectedTopic = quizState.topic,
                        progress = progress,
                        onTopicSelected = onTopicSelected,
                        onStartQuiz = { onStartQuiz(quizState.topic) }
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizLobbyView(
    selectedTopic: QuizTopic,
    progress: AppProgress,
    onTopicSelected: (QuizTopic) -> Unit,
    onStartQuiz: () -> Unit
) {
    val previewRocket = if (LocalInspectionMode.current) painterResource(R.drawable.img_quiz_rocket) else null

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .border(1.5.dp, SolarCoral.copy(alpha = 0.45f), RoundedCornerShape(28.dp))
    ) {
        AsyncImage(
            model = R.drawable.img_quiz_rocket,
            contentDescription = stringResource(R.string.cd_quiz_rocket),
            placeholder = previewRocket,
            error = previewRocket,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 10f)
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, CosmicNight.copy(alpha = 0.88f))
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            CosmicPillBadge(text = "READS ALOUD", accentColor = StarlightGold)
            Text(
                text = stringResource(R.string.quiz_title),
                style = MaterialTheme.typography.headlineLarge,
                color = CreamText
            )
            Text(
                text = stringResource(R.string.quiz_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MistText
            )
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        QuizStatCard(
            icon = Icons.Rounded.EmojiEvents,
            label = stringResource(R.string.quiz_best_label),
            value = "${progress.quizBestScore}/5",
            tint = StarlightGold,
            modifier = Modifier.weight(1f)
        )
        QuizStatCard(
            icon = Icons.Rounded.Star,
            label = "Quizzes Played",
            value = progress.quizzesCompleted.toString(),
            tint = NebulaMint,
            modifier = Modifier.weight(1f)
        )
    }

    CosmicGlassCard(
        modifier = Modifier.fillMaxWidth(),
        borderColor = CosmicOutline.copy(alpha = 0.55f),
        cornerRadius = 24.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Choose a Quiz Pack",
                style = MaterialTheme.typography.titleMedium,
                color = CreamText
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuizTopic.entries.forEach { topic ->
                    val selected = topic == selectedTopic
                    Surface(
                        onClick = { onTopicSelected(topic) },
                        shape = RoundedCornerShape(50),
                        color = if (selected) StarlightGold else CosmicCardElevated,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("quiz_topic_${topic.id}")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = topic.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) StarlightGoldDark else MistText,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }

    Button(
        onClick = onStartQuiz,
        colors = ButtonDefaults.buttonColors(
            containerColor = StarlightGold,
            contentColor = StarlightGoldDark
        ),
        shape = RoundedCornerShape(50),
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
            .testTag("start_quiz_button")
    ) {
        Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(26.dp))
        Spacer(Modifier.width(8.dp))
        Text(
            text = stringResource(R.string.quiz_start_button),
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Composable
private fun ActiveQuizView(
    quizState: QuizSessionState,
    voiceState: VoiceUiState,
    onRepeatQuestion: () -> Unit,
    onSelectOption: (QuizOption) -> Unit,
    onNextQuestion: () -> Unit
) {
    val question = quizState.currentQuestion ?: return
    val progressFraction = (quizState.currentIndex + 1).toFloat() / quizState.questions.size.coerceAtLeast(1)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        CosmicPillBadge(
            text = stringResource(R.string.quiz_question_counter, quizState.currentIndex + 1, quizState.questions.size),
            accentColor = NebulaMint
        )
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                Icon(Icons.Rounded.Star, contentDescription = null, tint = StarlightGold, modifier = Modifier.size(18.dp))
                Text("${quizState.score}", style = MaterialTheme.typography.titleMedium, color = CreamText)
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                Icon(Icons.Rounded.LocalFireDepartment, contentDescription = null, tint = SolarCoral, modifier = Modifier.size(18.dp))
                Text("${quizState.currentStreak}", style = MaterialTheme.typography.titleMedium, color = CreamText)
            }
        }
    }

    LinearProgressIndicator(
        progress = { progressFraction },
        color = StarlightGold,
        trackColor = CosmicCard,
        modifier = Modifier
            .fillMaxWidth()
            .height(10.dp)
            .clip(RoundedCornerShape(50))
    )

    CosmicGlassCard(
        modifier = Modifier.fillMaxWidth(),
        borderColor = StarlightGold.copy(alpha = 0.50f),
        cornerRadius = 28.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = question.prompt,
                style = MaterialTheme.typography.headlineMedium,
                color = CreamText,
                textAlign = TextAlign.Center
            )

            Surface(
                onClick = onRepeatQuestion,
                shape = RoundedCornerShape(50),
                color = CosmicCardElevated,
                modifier = Modifier
                    .height(48.dp)
                    .border(1.dp, StarlightGold.copy(alpha = 0.45f), RoundedCornerShape(50))
                    .testTag("repeat_question_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (voiceState.isSpeaking && voiceState.activeTag?.startsWith("quiz_") == true) {
                        VoiceWaveformIndicator(isSpeaking = true, color = StarlightGold, barHeight = 18.dp)
                    } else {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, tint = StarlightGold)
                    }
                    Text(
                        text = stringResource(R.string.quiz_hear_question),
                        style = MaterialTheme.typography.labelLarge,
                        color = CreamText
                    )
                }
            }
        }
    }

    // Answer cards
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        question.options.forEach { option ->
            val answered = quizState.selectedOptionId != null
            val isChosen = quizState.selectedOptionId == option.id
            val isCorrect = option.id == question.correctOptionId

            val bgColor = when {
                !answered -> CosmicCard.copy(alpha = 0.92f)
                isCorrect -> SuccessMint.copy(alpha = 0.24f)
                isChosen && !isCorrect -> GentleErrorCoral.copy(alpha = 0.24f)
                else -> CosmicCard.copy(alpha = 0.55f)
            }
            val borderColor = when {
                !answered -> CosmicOutline.copy(alpha = 0.65f)
                isCorrect -> SuccessMint
                isChosen && !isCorrect -> GentleErrorCoral
                else -> CosmicOutline.copy(alpha = 0.25f)
            }

            Surface(
                onClick = { onSelectOption(option) },
                enabled = !answered,
                shape = RoundedCornerShape(22.dp),
                color = bgColor,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .border(if (answered && (isCorrect || isChosen)) 2.dp else 1.2.dp, borderColor, RoundedCornerShape(22.dp))
                    .testTag("quiz_option_${option.id}")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    if (option.planetId != null) {
                        PlanetIllustration(
                            planetId = option.planetId,
                            modifier = Modifier.size(48.dp),
                            showCuteFace = false,
                            animateGlow = false
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(CosmicCardElevated),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.Star, contentDescription = null, tint = StarlightGold)
                        }
                    }
                    Text(
                        text = option.label,
                        style = MaterialTheme.typography.titleLarge,
                        color = CreamText,
                        modifier = Modifier.weight(1f)
                    )
                    if (answered && isCorrect) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = "Correct", tint = SuccessMint)
                    } else if (answered && isChosen && !isCorrect) {
                        Icon(Icons.Rounded.Cancel, contentDescription = "Incorrect", tint = GentleErrorCoral)
                    }
                }
            }
        }
    }

    AnimatedVisibility(
        visible = quizState.selectedOptionId != null,
        enter = fadeIn() + scaleIn(initialScale = 0.94f)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            CosmicGlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = if (quizState.isAnswerCorrect == true) SuccessMint else StarlightGold,
                cornerRadius = 22.dp
            ) {
                Text(
                    text = quizState.feedbackText,
                    style = MaterialTheme.typography.titleMedium,
                    color = CreamText,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }
            Button(
                onClick = onNextQuestion,
                colors = ButtonDefaults.buttonColors(
                    containerColor = StarlightGold,
                    contentColor = StarlightGoldDark
                ),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("next_question_button")
            ) {
                Text(
                    text = if (quizState.currentIndex == quizState.questions.lastIndex) "See My Score!" else stringResource(R.string.quiz_next_question),
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.width(8.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
        }
    }
}

@Composable
private fun QuizFinishedView(
    score: Int,
    total: Int,
    bestScore: Int,
    onPlayAgain: () -> Unit
) {
    val previewTrophy = if (LocalInspectionMode.current) painterResource(R.drawable.img_space_badge_trophy) else null

    CosmicGlassCard(
        modifier = Modifier.fillMaxWidth(),
        borderColor = StarlightGold,
        cornerRadius = 30.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AsyncImage(
                model = R.drawable.img_space_badge_trophy,
                contentDescription = stringResource(R.string.cd_trophy),
                placeholder = previewTrophy,
                error = previewTrophy,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(164.dp)
                    .clip(RoundedCornerShape(28.dp))
            )

            Text(
                text = stringResource(R.string.quiz_complete_title),
                style = MaterialTheme.typography.headlineLarge,
                color = StarlightGold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "You scored $score out of $total!",
                style = MaterialTheme.typography.headlineMedium,
                color = CreamText
            )
            CosmicPillBadge(
                text = "+${score * 2} BONUS STARS EARNED",
                accentColor = SuccessMint
            )
            Text(
                text = "Best Score: $bestScore / $total",
                style = MaterialTheme.typography.bodyMedium,
                color = MistText
            )

            Spacer(Modifier.height(4.dp))

            Button(
                onClick = onPlayAgain,
                colors = ButtonDefaults.buttonColors(
                    containerColor = StarlightGold,
                    contentColor = StarlightGoldDark
                ),
                shape = RoundedCornerShape(50),
                contentPadding = PaddingValues(horizontal = 28.dp, vertical = 14.dp),
                modifier = Modifier
                    .height(54.dp)
                    .testTag("play_again_button")
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.quiz_play_again), style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun QuizStatCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    tint: Color,
    modifier: Modifier = Modifier
) {
    CosmicGlassCard(
        modifier = modifier.height(74.dp),
        borderColor = tint.copy(alpha = 0.40f),
        cornerRadius = 22.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(26.dp))
            Column {
                Text(label, style = MaterialTheme.typography.labelSmall, color = MistText)
                Text(value, style = MaterialTheme.typography.titleLarge, color = CreamText)
            }
        }
    }
}
