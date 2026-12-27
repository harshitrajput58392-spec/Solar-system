package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AppProgress
import com.example.data.ExplorerBadge
import com.example.data.SolarSystemCatalog
import com.example.data.SpeechSpeed
import com.example.data.VoicePreset
import com.example.ui.components.CosmicGlassCard
import com.example.ui.components.CosmicPillBadge
import com.example.ui.components.CosmicStarfieldBackground
import com.example.ui.components.VoiceWaveformIndicator
import com.example.ui.theme.CosmicCard
import com.example.ui.theme.CosmicCardElevated
import com.example.ui.theme.CosmicOutline
import com.example.ui.theme.CreamText
import com.example.ui.theme.GentleErrorCoral
import com.example.ui.theme.MistText
import com.example.ui.theme.NebulaMint
import com.example.ui.theme.OrbitViolet
import com.example.ui.theme.SolarCoral
import com.example.ui.theme.StarlightGold
import com.example.ui.theme.StarlightGoldDark
import com.example.ui.theme.SuccessMint
import com.example.voice.VoiceUiState

@Composable
fun VoiceStudioScreen(
    progress: AppProgress,
    voiceState: VoiceUiState,
    onSelectPreset: (VoicePreset) -> Unit,
    onSelectSpeed: (SpeechSpeed) -> Unit,
    onToggleAutoRead: (Boolean) -> Unit,
    onSelectDeviceVoice: (String) -> Unit,
    onTestVoice: () -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showResetDialog by remember { mutableStateOf(false) }
    val badges = remember(progress) { SolarSystemCatalog.buildBadges(progress) }
    val previewTrophy = if (LocalInspectionMode.current) painterResource(R.drawable.img_space_badge_trophy) else null

    Box(modifier = modifier.fillMaxSize()) {
        CosmicStarfieldBackground(tintColor = NebulaMint)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 112.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = stringResource(R.string.studio_title),
                    style = MaterialTheme.typography.headlineLarge,
                    color = CreamText
                )
                Text(
                    text = stringResource(R.string.studio_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MistText
                )
            }

            if (voiceState.isUnavailable) {
                CosmicGlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = SolarCoral.copy(alpha = 0.6f),
                    cornerRadius = 20.dp
                ) {
                    Text(
                        text = stringResource(R.string.tts_unavailable_banner),
                        style = MaterialTheme.typography.bodySmall,
                        color = CreamText,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            // Rank & Trophy Card
            CosmicGlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = StarlightGold.copy(alpha = 0.50f),
                cornerRadius = 26.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    AsyncImage(
                        model = R.drawable.img_space_badge_trophy,
                        contentDescription = stringResource(R.string.cd_trophy),
                        placeholder = previewTrophy,
                        error = previewTrophy,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(86.dp)
                            .clip(RoundedCornerShape(20.dp))
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        CosmicPillBadge(
                            text = stringResource(R.string.section_progress).uppercase(),
                            accentColor = StarlightGold
                        )
                        Text(
                            text = progress.rankTitle,
                            style = MaterialTheme.typography.headlineMedium,
                            color = CreamText
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.Star, contentDescription = null, tint = StarlightGold, modifier = Modifier.size(16.dp))
                            Text(
                                text = "${progress.earnedStars} Stars · ${progress.discoveredPlanetIds.size}/9 Worlds",
                                style = MaterialTheme.typography.bodySmall,
                                color = MistText
                            )
                        }
                        LinearProgressIndicator(
                            progress = {
                                (progress.earnedStars.toFloat() / progress.nextRankStars.toFloat()).coerceIn(0f, 1f)
                            },
                            color = StarlightGold,
                            trackColor = CosmicCardElevated,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                        )
                    }
                }
            }

            // Character voice selector
            Text(
                text = stringResource(R.string.section_pick_voice),
                style = MaterialTheme.typography.titleLarge,
                color = CreamText
            )

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                VoicePreset.entries.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEach { preset ->
                            VoicePresetCard(
                                preset = preset,
                                selected = preset == progress.selectedVoicePreset,
                                isSpeakingThis = voiceState.isSpeaking && voiceState.activeTag == "preset_${preset.id}",
                                onClick = { onSelectPreset(preset) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Speed & Auto-read settings card
            CosmicGlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = CosmicOutline.copy(alpha = 0.55f),
                cornerRadius = 24.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = stringResource(R.string.section_speed),
                        style = MaterialTheme.typography.titleMedium,
                        color = CreamText
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SpeechSpeed.entries.forEach { speed ->
                            val selected = speed == progress.selectedSpeed
                            Surface(
                                onClick = { onSelectSpeed(speed) },
                                shape = RoundedCornerShape(50),
                                color = if (selected) NebulaMint else CosmicCardElevated,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("studio_speed_${speed.id}")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = speed.label,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (selected) Color(0xFF042D2A) else MistText
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.auto_read_title),
                                style = MaterialTheme.typography.titleSmall,
                                color = CreamText
                            )
                            Text(
                                text = stringResource(R.string.auto_read_desc),
                                style = MaterialTheme.typography.bodySmall,
                                color = MistText
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Switch(
                            checked = progress.autoReadEnabled,
                            onCheckedChange = onToggleAutoRead,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = StarlightGoldDark,
                                checkedTrackColor = StarlightGold
                            ),
                            modifier = Modifier.testTag("auto_read_switch")
                        )
                    }

                    Button(
                        onClick = onTestVoice,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = StarlightGold,
                            contentColor = StarlightGoldDark
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("test_voice_button")
                    ) {
                        if (voiceState.isSpeaking && voiceState.activeTag == "test_voice") {
                            VoiceWaveformIndicator(isSpeaking = true, color = StarlightGoldDark, barHeight = 18.dp)
                        } else {
                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
                        }
                        Spacer(Modifier.width(8.dp))
                        Text(stringResource(R.string.action_test_voice), style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            // Optional installed device voices selector
            if (voiceState.availableVoices.size > 1) {
                CosmicGlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = OrbitViolet.copy(alpha = 0.4f),
                    cornerRadius = 24.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.section_device_voices),
                            style = MaterialTheme.typography.titleMedium,
                            color = CreamText
                        )
                        voiceState.availableVoices.take(4).chunked(2).forEach { row ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                row.forEach { deviceVoice ->
                                    val selected = progress.selectedDeviceVoiceName == deviceVoice.name
                                    Surface(
                                        onClick = { onSelectDeviceVoice(deviceVoice.name) },
                                        shape = RoundedCornerShape(16.dp),
                                        color = if (selected) OrbitViolet.copy(alpha = 0.28f) else CosmicCardElevated,
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .border(
                                                1.dp,
                                                if (selected) OrbitViolet else Color.Transparent,
                                                RoundedCornerShape(16.dp)
                                            )
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.padding(horizontal = 10.dp)
                                        ) {
                                            Text(
                                                text = deviceVoice.displayLabel,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = CreamText,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Explorer Badges
            Text(
                text = stringResource(R.string.section_badges),
                style = MaterialTheme.typography.titleLarge,
                color = CreamText
            )

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                badges.chunked(2).forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        row.forEach { badge ->
                            BadgeCard(badge = badge, modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            // Reset progress action
            TextButton(
                onClick = { showResetDialog = true },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .height(48.dp)
                    .testTag("reset_progress_button")
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = null, tint = GentleErrorCoral, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.action_reset_progress),
                    style = MaterialTheme.typography.labelLarge,
                    color = GentleErrorCoral
                )
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            containerColor = CosmicCard,
            title = { Text(stringResource(R.string.reset_dialog_title), color = CreamText) },
            text = { Text(stringResource(R.string.reset_dialog_body), color = MistText) },
            confirmButton = {
                Button(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SolarCoral, contentColor = CreamText)
                ) {
                    Text(stringResource(R.string.action_confirm_reset))
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(stringResource(R.string.action_cancel), color = MistText)
                }
            }
        )
    }
}

@Composable
private fun VoicePresetCard(
    preset: VoicePreset,
    selected: Boolean,
    isSpeakingThis: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (icon: ImageVector, accent: Color) = when (preset) {
        VoicePreset.CAPTAIN_NOVA -> Icons.Rounded.RecordVoiceOver to StarlightGold
        VoicePreset.ZIPPY_ALIEN -> Icons.Rounded.AutoAwesome to NebulaMint
        VoicePreset.ROBO_BYTE -> Icons.Rounded.SmartToy to SolarCoral
        VoicePreset.SLEEPY_STAR -> Icons.Rounded.Bedtime to OrbitViolet
    }

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        color = if (selected) accent.copy(alpha = 0.22f) else CosmicCard.copy(alpha = 0.90f),
        modifier = modifier
            .height(114.dp)
            .border(
                width = if (selected) 2.dp else 1.dp,
                color = if (selected) accent else CosmicOutline.copy(alpha = 0.45f),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("voice_preset_${preset.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.22f)),
                    contentAlignment = Alignment.Center
                ) {
                    if (isSpeakingThis) {
                        VoiceWaveformIndicator(isSpeaking = true, color = accent, barHeight = 16.dp)
                    } else {
                        Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
                    }
                }
                if (selected) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = "Selected", tint = accent, modifier = Modifier.size(20.dp))
                }
            }
            Column {
                Text(
                    text = preset.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = CreamText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = preset.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MistText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun BadgeCard(badge: ExplorerBadge, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = if (badge.unlocked) badge.accentColor.copy(alpha = 0.16f) else CosmicCard.copy(alpha = 0.65f),
        modifier = modifier
            .height(112.dp)
            .border(
                1.2.dp,
                if (badge.unlocked) badge.accentColor.copy(alpha = 0.65f) else CosmicOutline.copy(alpha = 0.3f),
                RoundedCornerShape(22.dp)
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (badge.unlocked) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                    contentDescription = if (badge.unlocked) "Unlocked" else "Locked",
                    tint = if (badge.unlocked) badge.accentColor else MistText.copy(alpha = 0.45f),
                    modifier = Modifier.size(24.dp)
                )
                if (badge.unlocked) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = SuccessMint,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Column {
                Text(
                    text = badge.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (badge.unlocked) CreamText else MistText.copy(alpha = 0.7f),
                    maxLines = 1
                )
                Text(
                    text = badge.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (badge.unlocked) MistText else MistText.copy(alpha = 0.5f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
