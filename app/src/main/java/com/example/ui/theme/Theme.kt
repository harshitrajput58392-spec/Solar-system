package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val AstroKidsColorScheme = darkColorScheme(
    primary = StarlightGold,
    onPrimary = StarlightGoldDark,
    primaryContainer = CosmicCardElevated,
    onPrimaryContainer = StarlightGold,
    secondary = NebulaMint,
    onSecondary = NebulaMintDark,
    secondaryContainer = ColorTokens.MintContainer,
    onSecondaryContainer = CreamText,
    tertiary = SolarCoral,
    onTertiary = SolarCoralDark,
    tertiaryContainer = ColorTokens.CoralContainer,
    onTertiaryContainer = CreamText,
    background = CosmicNight,
    onBackground = CreamText,
    surface = CosmicSurface,
    onSurface = CreamText,
    surfaceVariant = CosmicCard,
    onSurfaceVariant = MistText,
    outline = CosmicOutline,
    outlineVariant = CosmicOutlineSoft,
    error = GentleErrorCoral,
    onError = SolarCoralDark
)

private object ColorTokens {
    val MintContainer = androidx.compose.ui.graphics.Color(0xFF16434D)
    val CoralContainer = androidx.compose.ui.graphics.Color(0xFF4A2535)
}

val AstroKidsShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(34.dp)
)

@Composable
fun AstroKidsTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AstroKidsColorScheme,
        typography = AstroKidsTypography,
        shapes = AstroKidsShapes,
        content = content
    )
}
