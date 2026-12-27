package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Public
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AppProgress
import com.example.data.CelestialBody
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
import com.example.ui.theme.MistText
import com.example.ui.theme.NebulaMint
import com.example.ui.theme.OrbitViolet
import com.example.ui.theme.SolarCoral
import com.example.ui.theme.StarlightGold
import com.example.ui.theme.StarlightGoldDark
import com.example.ui.theme.SuccessMint
import com.example.voice.VoiceUiState
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

private enum class ExploreViewMode { CARDS, ORBIT }

@Composable
fun ExploreScreen(
    bodies: List<CelestialBody>,
    progress: AppProgress,
    voiceState: VoiceUiState,
    onPlanetSelected: (CelestialBody) -> Unit,
    onQuickListen: (CelestialBody) -> Unit,
    onHearWelcome: () -> Unit,
    onStopVoice: () -> Unit,
    onCycleVoice: () -> Unit,
    modifier: Modifier = Modifier
) {
    var viewMode by remember { mutableStateOf(ExploreViewMode.CARDS) }
    var focusedOrbitPlanet by remember { mutableStateOf(bodies.firstOrNull { it.id == "earth" } ?: bodies.first()) }

    Box(modifier = modifier.fillMaxSize()) {
        CosmicStarfieldBackground(tintColor = OrbitViolet)

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val columns = if (maxWidth >= 600.dp) 3 else 2

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 12.dp,
                    bottom = 112.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item(span = { GridItemSpan(columns) }) {
                    HeroBannerCard(
                        progress = progress,
                        voiceState = voiceState,
                        onHearWelcome = onHearWelcome,
                        onStopVoice = onStopVoice
                    )
                }

                item(span = { GridItemSpan(columns) }) {
                    StatsAndVoiceStrip(
                        discoveredCount = progress.discoveredPlanetIds.size,
                        totalCount = bodies.size,
                        stars = progress.earnedStars,
                        voiceName = progress.selectedVoicePreset.title.substringBefore(" "),
                        onCycleVoice = onCycleVoice
                    )
                }

                item(span = { GridItemSpan(columns) }) {
                    SectionHeaderWithToggle(
                        viewMode = viewMode,
                        onModeChange = { viewMode = it }
                    )
                }

                if (viewMode == ExploreViewMode.ORBIT) {
                    item(span = { GridItemSpan(columns) }) {
                        AnimatedContent(targetState = focusedOrbitPlanet, label = "orbit_view") { activeBody ->
                            OrbitExplorerCard(
                                bodies = bodies,
                                activeBody = activeBody,
                                discoveredIds = progress.discoveredPlanetIds,
                                onOrbitPlanetTapped = { tapped ->
                                    focusedOrbitPlanet = tapped
                                    onQuickListen(tapped)
                                },
                                onOpenStory = { onPlanetSelected(activeBody) }
                            )
                        }
                    }
                } else {
                    items(items = bodies, key = { it.id }) { body ->
                        PlanetGridCard(
                            body = body,
                            isDiscovered = body.id in progress.discoveredPlanetIds,
                            isSpeakingThis = voiceState.isSpeaking && voiceState.activeTag == "card_${body.id}",
                            onCardClick = { onPlanetSelected(body) },
                            onListenClick = { onQuickListen(body) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroBannerCard(
    progress: AppProgress,
    voiceState: VoiceUiState,
    onHearWelcome: () -> Unit,
    onStopVoice: () -> Unit
) {
    val previewHero = if (LocalInspectionMode.current) painterResource(R.drawable.img_hero_solar_system) else null
    val previewGuide = if (LocalInspectionMode.current) painterResource(R.drawable.img_astronaut_guide) else null

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .border(1.5.dp, StarlightGold.copy(alpha = 0.35f), RoundedCornerShape(28.dp))
            .background(CosmicCard)
    ) {
        AsyncImage(
            model = R.drawable.img_hero_solar_system,
            contentDescription = stringResource(R.string.cd_hero_banner),
            placeholder = previewHero,
            error = previewHero,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 10f)
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            CosmicNight.copy(alpha = 0.90f),
                            CosmicNight.copy(alpha = 0.56f),
                            Color.Transparent
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AsyncImage(
                    model = R.drawable.img_astronaut_guide,
                    contentDescription = stringResource(R.string.cd_astronaut_guide),
                    placeholder = previewGuide,
                    error = previewGuide,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .border(2.dp, StarlightGold, CircleShape)
                )
                Column {
                    CosmicPillBadge(
                        text = progress.selectedVoicePreset.title.uppercase(),
                        accentColor = StarlightGold
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = stringResource(R.string.hero_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = CreamText,
                        maxLines = 2
                    )
                }
            }

            Text(
                text = stringResource(R.string.hero_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MistText
            )

            Spacer(Modifier.height(2.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = if (voiceState.isSpeaking) onStopVoice else onHearWelcome,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (voiceState.isSpeaking) SolarCoral else StarlightGold,
                        contentColor = StarlightGoldDark
                    ),
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("hero_voice_button")
                ) {
                    Icon(
                        imageVector = if (voiceState.isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = stringResource(
                            if (voiceState.isSpeaking) R.string.action_stop_voice else R.string.action_hear_welcome
                        ),
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                if (voiceState.isSpeaking) {
                    VoiceWaveformIndicator(
                        isSpeaking = true,
                        color = StarlightGold,
                        barHeight = 24.dp
                    )
                }
            }
        }
    }
}

@Composable
private fun StatsAndVoiceStrip(
    discoveredCount: Int,
    totalCount: Int,
    stars: Int,
    voiceName: String,
    onCycleVoice: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        MiniStatChip(
            icon = Icons.Rounded.Public,
            label = stringResource(R.string.stat_discovered),
            value = "$discoveredCount/$totalCount",
            tint = NebulaMint,
            modifier = Modifier.weight(1f)
        )
        MiniStatChip(
            icon = Icons.Rounded.Star,
            label = stringResource(R.string.stat_stars),
            value = stars.toString(),
            tint = StarlightGold,
            modifier = Modifier.weight(1f)
        )
        Surface(
            onClick = onCycleVoice,
            shape = RoundedCornerShape(20.dp),
            color = CosmicCardElevated.copy(alpha = 0.92f),
            modifier = Modifier
                .weight(1.15f)
                .height(64.dp)
                .border(1.dp, OrbitViolet.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
                .testTag("quick_voice_switch_chip")
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(Icons.Rounded.RecordVoiceOver, contentDescription = null, tint = OrbitViolet, modifier = Modifier.size(20.dp))
                Column {
                    Text(
                        text = stringResource(R.string.stat_voice),
                        style = MaterialTheme.typography.labelSmall,
                        color = MistText,
                        maxLines = 1
                    )
                    Text(
                        text = voiceName,
                        style = MaterialTheme.typography.titleSmall,
                        color = CreamText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun MiniStatChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    tint: Color,
    modifier: Modifier = Modifier
) {
    CosmicGlassCard(
        modifier = modifier.height(64.dp),
        borderColor = tint.copy(alpha = 0.35f),
        cornerRadius = 20.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
            Column {
                Text(label, style = MaterialTheme.typography.labelSmall, color = MistText, maxLines = 1)
                Text(value, style = MaterialTheme.typography.titleMedium, color = CreamText, maxLines = 1)
            }
        }
    }
}

@Composable
private fun SectionHeaderWithToggle(
    viewMode: ExploreViewMode,
    onModeChange: (ExploreViewMode) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.section_choose_world),
            style = MaterialTheme.typography.headlineMedium,
            color = CreamText
        )

        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(CosmicCard)
                .border(1.dp, CosmicOutline.copy(alpha = 0.55f), RoundedCornerShape(50))
                .padding(3.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            ModePillButton(
                selected = viewMode == ExploreViewMode.CARDS,
                icon = Icons.Rounded.GridView,
                label = stringResource(R.string.mode_cards),
                onClick = { onModeChange(ExploreViewMode.CARDS) },
                testTag = "toggle_cards_mode"
            )
            ModePillButton(
                selected = viewMode == ExploreViewMode.ORBIT,
                icon = Icons.Rounded.Public,
                label = stringResource(R.string.mode_orbit),
                onClick = { onModeChange(ExploreViewMode.ORBIT) },
                testTag = "toggle_orbit_mode"
            )
        }
    }
}

@Composable
private fun ModePillButton(
    selected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (selected) StarlightGold else Color.Transparent,
        modifier = Modifier
            .height(48.dp)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) StarlightGoldDark else MistText,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (selected) StarlightGoldDark else MistText
            )
        }
    }
}

@Composable
private fun PlanetGridCard(
    body: CelestialBody,
    isDiscovered: Boolean,
    isSpeakingThis: Boolean,
    onCardClick: () -> Unit,
    onListenClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isSpeakingThis) 1.03f else 1.0f,
        animationSpec = spring(dampingRatio = 0.6f),
        label = "planet_card_scale"
    )

    Surface(
        onClick = onCardClick,
        shape = RoundedCornerShape(26.dp),
        color = CosmicCard.copy(alpha = 0.92f),
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .border(
                width = if (isSpeakingThis) 2.dp else 1.2.dp,
                color = if (isSpeakingThis) StarlightGold else body.accentColor.copy(alpha = 0.38f),
                shape = RoundedCornerShape(26.dp)
            )
            .testTag("planet_card_${body.id}")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            body.glowColor.copy(alpha = 0.16f),
                            CosmicCard.copy(alpha = 0.96f)
                        )
                    )
                )
                .padding(12.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CosmicPillBadge(
                        text = body.orderLabel,
                        accentColor = body.accentColor
                    )
                    if (isDiscovered) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = stringResource(R.string.badge_discovered),
                            tint = SuccessMint,
                            modifier = Modifier.size(20.dp)
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = MistText.copy(alpha = 0.45f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                PlanetIllustration(
                    planetId = body.id,
                    modifier = Modifier
                        .size(92.dp)
                        .padding(vertical = 4.dp),
                    showCuteFace = true,
                    animateGlow = isSpeakingThis
                )

                Text(
                    text = body.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = CreamText,
                    maxLines = 1
                )
                Text(
                    text = body.nickname,
                    style = MaterialTheme.typography.bodySmall,
                    color = MistText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(6.dp))

                Surface(
                    onClick = onListenClick,
                    shape = RoundedCornerShape(50),
                    color = if (isSpeakingThis) StarlightGold else body.accentColor.copy(alpha = 0.22f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("listen_button_${body.id}")
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (isSpeakingThis) {
                            VoiceWaveformIndicator(
                                isSpeaking = true,
                                color = StarlightGoldDark,
                                barHeight = 16.dp
                            )
                        } else {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = "Listen to ${body.name}",
                                tint = body.accentColor,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (isSpeakingThis) "Speaking…" else stringResource(R.string.action_listen),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isSpeakingThis) StarlightGoldDark else CreamText
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun OrbitExplorerCard(
    bodies: List<CelestialBody>,
    activeBody: CelestialBody,
    discoveredIds: Set<String>,
    onOrbitPlanetTapped: (CelestialBody) -> Unit,
    onOpenStory: () -> Unit
) {
    val transition = rememberInfiniteTransition(label = "orbit_spin")
    val elapsed by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 36000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "angle"
    )
    val density = LocalDensity.current

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CosmicGlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = OrbitViolet.copy(alpha = 0.45f),
            cornerRadius = 28.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.orbit_hint),
                    style = MaterialTheme.typography.bodySmall,
                    color = MistText
                )
                Spacer(Modifier.height(8.dp))

                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                ) {
                    val boxSizePx = with(density) { maxWidth.toPx() }
                    val centerPx = Offset(boxSizePx / 2f, boxSizePx / 2f)
                    val maxRadiusPx = boxSizePx * 0.44f

                    // Compute current positions
                    val positions = bodies.map { body ->
                        val angleRad = ((body.initialAngleDeg + elapsed * body.orbitSpeedFactor) * PI / 180.0).toFloat()
                        val dist = maxRadiusPx * body.orbitRadiusFraction
                        body to Offset(centerPx.x + cos(angleRad) * dist, centerPx.y + sin(angleRad) * dist)
                    }

                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(positions) {
                                detectTapGestures { tap ->
                                    val closest = positions.minByOrNull { (_, pos) ->
                                        (tap - pos).getDistance()
                                    }
                                    if (closest != null && (tap - closest.second).getDistance() < boxSizePx * 0.14f) {
                                        onOrbitPlanetTapped(closest.first)
                                    }
                                }
                            }
                    ) {
                        val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 10f))
                        bodies.drop(1).forEach { body ->
                            drawCircle(
                                color = if (body.id == activeBody.id) body.accentColor.copy(alpha = 0.72f)
                                else Color.White.copy(alpha = 0.18f),
                                radius = maxRadiusPx * body.orbitRadiusFraction,
                                center = centerPx,
                                style = Stroke(width = if (body.id == activeBody.id) 3.5f else 1.8f, pathEffect = dash)
                            )
                        }
                    }

                    // Render actual glowing animated planets on top of orbit rings
                    positions.forEach { (body, pos) ->
                        val dotDp = if (body.id == activeBody.id) body.orbitDotSizeDp + 10f else body.orbitDotSizeDp
                        val dotSizePx = with(density) { dotDp.dp.toPx() }
                        val x = (pos.x - dotSizePx / 2f).roundToInt()
                        val y = (pos.y - dotSizePx / 2f).roundToInt()

                        Box(
                            modifier = Modifier
                                .offset { IntOffset(x, y) }
                                .size(dotDp.dp)
                                .then(
                                    if (body.id == activeBody.id) {
                                        Modifier
                                            .clip(CircleShape)
                                            .border(2.dp, StarlightGold, CircleShape)
                                    } else {
                                        Modifier
                                    }
                                )
                                .clickable { onOrbitPlanetTapped(body) }
                        ) {
                            PlanetIllustration(
                                planetId = body.id,
                                modifier = Modifier.fillMaxSize(),
                                showCuteFace = body.id == "sun" || body.id == activeBody.id,
                                animateGlow = body.id == activeBody.id || body.id == "sun"
                            )
                        }
                    }
                }
            }
        }

        // Focused planet quick preview bar
        CosmicGlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = activeBody.accentColor.copy(alpha = 0.55f),
            cornerRadius = 24.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PlanetIllustration(
                    planetId = activeBody.id,
                    modifier = Modifier.size(62.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(activeBody.name, style = MaterialTheme.typography.titleLarge, color = CreamText)
                        if (activeBody.id in discoveredIds) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessMint, modifier = Modifier.size(16.dp))
                        }
                    }
                    Text(
                        text = activeBody.quickTeaser,
                        style = MaterialTheme.typography.bodySmall,
                        color = MistText,
                        maxLines = 2
                    )
                }
                Button(
                    onClick = onOpenStory,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StarlightGold,
                        contentColor = StarlightGoldDark
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("orbit_open_story_button")
                ) {
                    Text(stringResource(R.string.action_open_story), style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
