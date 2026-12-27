package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppProgress
import com.example.data.CelestialBody
import com.example.data.FunFact
import com.example.data.PlanetStat
import com.example.data.SpeechSpeed
import com.example.ui.components.CosmicGlassCard
import com.example.ui.components.CosmicPillBadge
import com.example.ui.components.CosmicStarfieldBackground
import com.example.ui.components.PlanetIllustration
import com.example.ui.components.VoiceWaveformIndicator
import com.example.ui.theme.CosmicCard
import com.example.ui.theme.CosmicCardElevated
import com.example.ui.theme.CosmicOutline
import com.example.ui.theme.CreamText
import com.example.ui.theme.MistText
import com.example.ui.theme.NebulaMint
import com.example.ui.theme.SolarCoral
import com.example.ui.theme.StarlightGold
import com.example.ui.theme.StarlightGoldDark
import com.example.ui.theme.SuccessMint
import com.example.voice.VoiceUiState
import kotlinx.coroutines.delay

@Composable
fun PlanetDetailScreen(
    body: CelestialBody,
    progress: AppProgress,
    voiceState: VoiceUiState,
    showDiscoveryBanner: Boolean,
    hasPrevious: Boolean,
    hasNext: Boolean,
    onBack: () -> Unit,
    onOpened: () -> Unit,
    onDismissDiscovery: () -> Unit,
    onPlanetTapHello: () -> Unit,
    onReadStory: () -> Unit,
    onReadSingleParagraph: (Int) -> Unit,
    onReadFact: (FunFact) -> Unit,
    onReadAllFacts: () -> Unit,
    onReadStat: (PlanetStat, Int) -> Unit,
    onStopVoice: () -> Unit,
    onSpeedSelected: (SpeechSpeed) -> Unit,
    onCycleVoice: () -> Unit,
    onPreviousWorld: () -> Unit,
    onNextWorld: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember(body.id) { mutableIntStateOf(0) }
    var bouncePlanet by remember { mutableStateOf(false) }

    LaunchedEffect(body.id) {
        onOpened()
    }

    LaunchedEffect(bouncePlanet) {
        if (bouncePlanet) {
            delay(260)
            bouncePlanet = false
        }
    }

    LaunchedEffect(showDiscoveryBanner) {
        if (showDiscoveryBanner) {
            delay(3600)
            onDismissDiscovery()
        }
    }

    val planetScale by animateFloatAsState(
        targetValue = if (bouncePlanet) 1.13f else 1.0f,
        animationSpec = spring(dampingRatio = 0.42f, stiffness = 420f),
        label = "planet_bounce"
    )

    Box(modifier = modifier.fillMaxSize()) {
        CosmicStarfieldBackground(tintColor = body.glowColor)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .align(Alignment.TopCenter)
        ) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("planet_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = CreamText
                    )
                }

                CosmicPillBadge(
                    text = "${body.orderLabel} · ${body.type.label}",
                    accentColor = body.accentColor
                )

                Surface(
                    onClick = onCycleVoice,
                    shape = RoundedCornerShape(50),
                    color = CosmicCardElevated.copy(alpha = 0.9f),
                    modifier = Modifier
                        .height(48.dp)
                        .border(1.dp, body.accentColor.copy(alpha = 0.4f), RoundedCornerShape(50))
                        .testTag("detail_voice_cycle")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.RecordVoiceOver,
                            contentDescription = null,
                            tint = StarlightGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = progress.selectedVoicePreset.title.substringBefore(" "),
                            style = MaterialTheme.typography.labelMedium,
                            color = CreamText
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Discovery celebration banner
                item {
                    AnimatedVisibility(
                        visible = showDiscoveryBanner,
                        enter = fadeIn() + scaleIn(initialScale = 0.9f),
                        exit = fadeOut()
                    ) {
                        CosmicGlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            borderColor = StarlightGold,
                            backgroundColor = StarlightGold.copy(alpha = 0.22f),
                            cornerRadius = 22.dp
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Rounded.Star, contentDescription = null, tint = StarlightGold)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "New World Discovered! +3 Stars!",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = CreamText
                                )
                            }
                        }
                    }
                }

                // Planet hero centerpiece
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val planetCd = stringResource(R.string.cd_planet_illustration, body.name)
                        Box(
                            modifier = Modifier
                                .size(196.dp)
                                .scale(planetScale)
                                .clip(CircleShape)
                                .semantics { contentDescription = planetCd }
                                .clickable {
                                    bouncePlanet = true
                                    onPlanetTapHello()
                                }
                                .testTag("planet_tap_hero"),
                            contentAlignment = Alignment.Center
                        ) {
                            PlanetIllustration(
                                planetId = body.id,
                                modifier = Modifier.fillMaxSize(),
                                showCuteFace = true,
                                animateGlow = true
                            )
                        }

                        Text(
                            text = body.name,
                            style = MaterialTheme.typography.displayMedium,
                            color = CreamText,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = body.nickname,
                            style = MaterialTheme.typography.titleMedium,
                            color = body.accentColor,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = stringResource(R.string.tap_planet_hint, body.name),
                            style = MaterialTheme.typography.bodySmall,
                            color = MistText
                        )
                    }
                }

                // Voice playback control bar
                item {
                    VoiceControlBar(
                        isSpeaking = voiceState.isSpeaking,
                        selectedSpeed = progress.selectedSpeed,
                        accentColor = body.accentColor,
                        onReadClick = {
                            if (voiceState.isSpeaking) {
                                onStopVoice()
                            } else {
                                if (selectedTab == 1) onReadAllFacts() else onReadStory()
                            }
                        },
                        onSpeedSelected = onSpeedSelected
                    )
                }

                // Section tabs
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(50))
                            .background(CosmicCard)
                            .border(1.dp, CosmicOutline.copy(alpha = 0.45f), RoundedCornerShape(50))
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        val tabs = listOf(
                            stringResource(R.string.tab_story),
                            stringResource(R.string.tab_facts),
                            stringResource(R.string.tab_stats)
                        )
                        tabs.forEachIndexed { idx, label ->
                            val selected = selectedTab == idx
                            Surface(
                                onClick = { selectedTab = idx },
                                shape = RoundedCornerShape(50),
                                color = if (selected) body.accentColor else Color.Transparent,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("detail_tab_$idx")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (selected) StarlightGoldDark else MistText,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }

                when (selectedTab) {
                    0 -> {
                        // Hello speech bubble
                        item {
                            val isHelloActive = voiceState.isSpeaking && voiceState.activeTag == "hello_${body.id}"
                            HighlightableVoiceCard(
                                title = "${body.name} Says Hi!",
                                bodyText = "“${body.helloLine}”",
                                isActive = isHelloActive,
                                accentColor = body.accentColor,
                                onClick = {
                                    bouncePlanet = true
                                    onPlanetTapHello()
                                }
                            )
                        }
                        itemsIndexed(body.storyParagraphs) { index, paragraph ->
                            val isActive = voiceState.isSpeaking && voiceState.activeTag == "story_${body.id}_$index"
                            HighlightableVoiceCard(
                                title = "Story Part ${index + 1}",
                                bodyText = paragraph,
                                isActive = isActive,
                                accentColor = body.accentColor,
                                onClick = { onReadSingleParagraph(index) }
                            )
                        }
                    }
                    1 -> {
                        itemsIndexed(body.funFacts) { _, fact ->
                            val isActive = voiceState.isSpeaking && voiceState.activeTag == "fact_${fact.id}"
                            val listened = fact.id in progress.listenedFactIds
                            HighlightableVoiceCard(
                                title = fact.title,
                                bodyText = fact.text,
                                isActive = isActive,
                                isCompleted = listened,
                                accentColor = NebulaMint,
                                onClick = { onReadFact(fact) }
                            )
                        }
                    }
                    else -> {
                        // Visual size comparison card
                        item {
                            SizeComparisonCard(body = body)
                        }
                        itemsIndexed(body.stats) { idx, stat ->
                            val isActive = voiceState.isSpeaking && voiceState.activeTag == "stat_${body.id}_$idx"
                            HighlightableStatRow(
                                stat = stat,
                                isActive = isActive,
                                accentColor = body.accentColor,
                                onClick = { onReadStat(stat, idx) }
                            )
                        }
                    }
                }
            }

            // Bottom Previous / Next navigation strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color(0xFF0C122D).copy(alpha = 0.94f))
                        )
                    )
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    onClick = onPreviousWorld,
                    enabled = hasPrevious,
                    shape = RoundedCornerShape(50),
                    color = if (hasPrevious) CosmicCardElevated else CosmicCard.copy(alpha = 0.4f),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .border(
                            1.dp,
                            if (hasPrevious) CosmicOutline else Color.Transparent,
                            RoundedCornerShape(50)
                        )
                        .testTag("previous_planet_button")
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = null,
                            tint = if (hasPrevious) CreamText else MistText.copy(alpha = 0.4f),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            stringResource(R.string.action_previous_world),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (hasPrevious) CreamText else MistText.copy(alpha = 0.4f)
                        )
                    }
                }

                Button(
                    onClick = onNextWorld,
                    enabled = hasNext,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StarlightGold,
                        contentColor = StarlightGoldDark,
                        disabledContainerColor = CosmicCard.copy(alpha = 0.4f),
                        disabledContentColor = MistText.copy(alpha = 0.4f)
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("next_planet_button")
                ) {
                    Text(stringResource(R.string.action_next_world), style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun VoiceControlBar(
    isSpeaking: Boolean,
    selectedSpeed: SpeechSpeed,
    accentColor: Color,
    onReadClick: () -> Unit,
    onSpeedSelected: (SpeechSpeed) -> Unit
) {
    CosmicGlassCard(
        modifier = Modifier.fillMaxWidth(),
        borderColor = if (isSpeaking) StarlightGold else accentColor.copy(alpha = 0.4f),
        cornerRadius = 26.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onReadClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSpeaking) SolarCoral else StarlightGold,
                        contentColor = StarlightGoldDark
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag("read_story_button")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = stringResource(if (isSpeaking) R.string.action_reading_now else R.string.action_read_story),
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Box(
                    modifier = Modifier
                        .height(52.dp)
                        .clip(RoundedCornerShape(50))
                        .background(CosmicCardElevated)
                        .padding(horizontal = 14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (isSpeaking) {
                        VoiceWaveformIndicator(isSpeaking = true, color = StarlightGold, barHeight = 22.dp)
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.GraphicEq,
                            contentDescription = null,
                            tint = MistText,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Speed:",
                    style = MaterialTheme.typography.labelMedium,
                    color = MistText
                )
                SpeechSpeed.entries.forEach { speed ->
                    val selected = speed == selectedSpeed
                    Surface(
                        onClick = { onSpeedSelected(speed) },
                        shape = RoundedCornerShape(50),
                        color = if (selected) accentColor.copy(alpha = 0.28f) else CosmicCardElevated,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .border(
                                1.dp,
                                if (selected) accentColor else Color.Transparent,
                                RoundedCornerShape(50)
                            )
                            .testTag("speed_chip_${speed.id}")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = speed.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) CreamText else MistText
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HighlightableVoiceCard(
    title: String,
    bodyText: String,
    isActive: Boolean,
    accentColor: Color,
    isCompleted: Boolean = false,
    onClick: () -> Unit
) {
    val borderColor by animateColorAsState(
        targetValue = if (isActive) StarlightGold else accentColor.copy(alpha = 0.30f),
        label = "voice_card_border"
    )
    val bgColor by animateColorAsState(
        targetValue = if (isActive) StarlightGold.copy(alpha = 0.16f) else CosmicCard.copy(alpha = 0.90f),
        label = "voice_card_bg"
    )

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = bgColor,
        modifier = Modifier
            .fillMaxWidth()
            .border(if (isActive) 2.dp else 1.dp, borderColor, RoundedCornerShape(24.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(if (isActive) StarlightGold else accentColor.copy(alpha = 0.22f)),
                contentAlignment = Alignment.Center
            ) {
                if (isActive) {
                    VoiceWaveformIndicator(isSpeaking = true, color = StarlightGoldDark, barHeight = 16.dp)
                } else {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = "Hear $title",
                        tint = accentColor,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isActive) StarlightGold else CreamText
                    )
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Listened",
                            tint = SuccessMint,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Text(
                    text = bodyText,
                    style = MaterialTheme.typography.bodyLarge,
                    color = CreamText.copy(alpha = 0.94f)
                )
            }
        }
    }
}

@Composable
private fun HighlightableStatRow(
    stat: PlanetStat,
    isActive: Boolean,
    accentColor: Color,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = if (isActive) StarlightGold.copy(alpha = 0.16f) else CosmicCard.copy(alpha = 0.90f),
        modifier = Modifier
            .fillMaxWidth()
            .height(68.dp)
            .border(
                if (isActive) 2.dp else 1.dp,
                if (isActive) StarlightGold else accentColor.copy(alpha = 0.25f),
                RoundedCornerShape(20.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(stat.label, style = MaterialTheme.typography.labelMedium, color = MistText)
                Text(stat.value, style = MaterialTheme.typography.titleMedium, color = CreamText)
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = "Hear ${stat.label}",
                tint = if (isActive) StarlightGold else accentColor,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun SizeComparisonCard(body: CelestialBody) {
    val planetDisplayDp = when {
        body.earthSizeRatio >= 20f -> 86.dp
        body.earthSizeRatio >= 8f -> 72.dp
        body.earthSizeRatio >= 3f -> 56.dp
        body.earthSizeRatio >= 0.9f -> 38.dp
        else -> 24.dp
    }

    CosmicGlassCard(
        modifier = Modifier.fillMaxWidth(),
        borderColor = body.accentColor.copy(alpha = 0.45f),
        cornerRadius = 24.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = StarlightGold, modifier = Modifier.size(18.dp))
                Text(
                    text = stringResource(R.string.size_compare_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = CreamText
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(96.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    PlanetIllustration("earth", modifier = Modifier.size(38.dp), showCuteFace = false)
                    Spacer(Modifier.height(4.dp))
                    Text("Earth", style = MaterialTheme.typography.labelSmall, color = MistText)
                }

                Text("vs", style = MaterialTheme.typography.titleMedium, color = MistText.copy(alpha = 0.7f))

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    PlanetIllustration(body.id, modifier = Modifier.size(planetDisplayDp), showCuteFace = false)
                    Spacer(Modifier.height(4.dp))
                    Text(body.name, style = MaterialTheme.typography.labelSmall, color = body.accentColor)
                }
            }

            Text(
                text = body.earthSizeLabel,
                style = MaterialTheme.typography.bodyMedium,
                color = StarlightGold,
                textAlign = TextAlign.Center
            )
        }
    }
}
