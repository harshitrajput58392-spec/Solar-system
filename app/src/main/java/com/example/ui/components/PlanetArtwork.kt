package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.ui.theme.CosmicAbyss
import com.example.ui.theme.CosmicNight
import com.example.ui.theme.EarthLand
import com.example.ui.theme.EarthOcean
import com.example.ui.theme.JupiterColor
import com.example.ui.theme.MarsColor
import com.example.ui.theme.MercuryColor
import com.example.ui.theme.NebulaMint
import com.example.ui.theme.NeptuneColor
import com.example.ui.theme.OrbitViolet
import com.example.ui.theme.SaturnColor
import com.example.ui.theme.SolarCoral
import com.example.ui.theme.StarlightGold
import com.example.ui.theme.SunCore
import com.example.ui.theme.SunGlow
import com.example.ui.theme.UranusColor
import com.example.ui.theme.VenusColor
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class StarPoint(val x: Float, val y: Float, val radius: Float, val phase: Float, val tint: Color)

@Composable
fun CosmicStarfieldBackground(
    tintColor: Color = OrbitViolet,
    modifier: Modifier = Modifier
) {
    val stars = remember {
        val rng = Random(42)
        val palette = listOf(Color(0xFFFFF8EB), Color(0xFFFFE5A0), Color(0xFFB3E5FF), Color(0xFFD8CCFF))
        List(52) {
            StarPoint(
                x = rng.nextFloat(),
                y = rng.nextFloat(),
                radius = 1.0f + rng.nextFloat() * 2.2f,
                phase = rng.nextFloat() * 6.28f,
                tint = palette[rng.nextInt(palette.size)]
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "stars")
    val twinkle by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing), RepeatMode.Restart),
        label = "twinkle"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        CosmicNight,
                        Color(0xFF141E48),
                        CosmicAbyss
                    )
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Soft nebula wash
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(tintColor.copy(alpha = 0.22f), Color.Transparent),
                    center = Offset(size.width * 0.85f, size.height * 0.14f),
                    radius = size.minDimension * 0.72f
                ),
                radius = size.minDimension * 0.72f,
                center = Offset(size.width * 0.85f, size.height * 0.14f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(NebulaMint.copy(alpha = 0.10f), Color.Transparent),
                    center = Offset(size.width * 0.12f, size.height * 0.65f),
                    radius = size.minDimension * 0.65f
                ),
                radius = size.minDimension * 0.65f,
                center = Offset(size.width * 0.12f, size.height * 0.65f)
            )

            stars.forEach { star ->
                val alpha = 0.35f + 0.55f * ((sin(twinkle + star.phase) + 1f) * 0.5f)
                drawCircle(
                    color = star.tint.copy(alpha = alpha),
                    radius = star.radius * density * 0.6f,
                    center = Offset(star.x * size.width, star.y * size.height)
                )
            }
        }
    }
}

@Composable
fun PlanetIllustration(
    planetId: String,
    modifier: Modifier = Modifier,
    showCuteFace: Boolean = true,
    animateGlow: Boolean = true
) {
    val transition = rememberInfiniteTransition(label = "planet_$planetId")
    val pulse by transition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(tween(2400, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "glow_pulse"
    )
    val effectivePulse = if (animateGlow) pulse else 1f

    Canvas(modifier = modifier) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val radius = size.minDimension * when (planetId) {
            "saturn" -> 0.27f
            "sun" -> 0.32f
            "uranus" -> 0.29f
            else -> 0.36f
        }

        when (planetId) {
            "sun" -> drawSun(center, radius, effectivePulse)
            "mercury" -> drawMercury(center, radius, effectivePulse)
            "venus" -> drawVenus(center, radius, effectivePulse)
            "earth" -> drawEarth(center, radius, effectivePulse)
            "mars" -> drawMars(center, radius, effectivePulse)
            "jupiter" -> drawJupiter(center, radius, effectivePulse)
            "saturn" -> drawSaturn(center, radius, effectivePulse)
            "uranus" -> drawUranus(center, radius, effectivePulse)
            "neptune" -> drawNeptune(center, radius, effectivePulse)
            else -> drawEarth(center, radius, effectivePulse)
        }

        if (showCuteFace) {
            drawCuteFace(
                center = center,
                radius = radius,
                darkInk = planetId in setOf("sun", "saturn", "venus", "mercury", "uranus")
            )
        }
    }
}

private fun DrawScope.drawGlow(center: Offset, radius: Float, color: Color, pulse: Float, strength: Float = 0.35f) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(color.copy(alpha = strength), Color.Transparent),
            center = center,
            radius = radius * 1.65f * pulse
        ),
        radius = radius * 1.65f * pulse,
        center = center
    )
}

private fun DrawScope.drawSun(center: Offset, r: Float, pulse: Float) {
    drawGlow(center, r, SunGlow, pulse, strength = 0.55f)
    val rays = 12
    for (i in 0 until rays) {
        val angleDeg = i * (360f / rays)
        rotate(degrees = angleDeg, pivot = center) {
            val rayPath = Path().apply {
                moveTo(center.x - r * 0.16f, center.y - r * 0.90f)
                lineTo(center.x, center.y - r * (1.28f + (if (i % 2 == 0) 0.10f else 0.0f)) * pulse)
                lineTo(center.x + r * 0.16f, center.y - r * 0.90f)
                close()
            }
            drawPath(rayPath, color = if (i % 2 == 0) SunGlow else StarlightGold)
        }
    }
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFFF3B0), SunCore, SunGlow, Color(0xFFF77F00)),
            center = Offset(center.x - r * 0.25f, center.y - r * 0.25f),
            radius = r * 1.35f
        ),
        radius = r,
        center = center
    )
}

private fun DrawScope.drawMercury(center: Offset, r: Float, pulse: Float) {
    drawGlow(center, r, MercuryColor, pulse, 0.28f)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFE4E2ED), MercuryColor, Color(0xFF7B778F)),
            center = Offset(center.x - r * 0.3f, center.y - r * 0.3f),
            radius = r * 1.4f
        ),
        radius = r,
        center = center
    )
    drawCircle(Color(0xFF8C87A1).copy(alpha = 0.6f), r * 0.16f, Offset(center.x - r * 0.42f, center.y - r * 0.34f))
    drawCircle(Color(0xFF7A758E).copy(alpha = 0.55f), r * 0.12f, Offset(center.x + r * 0.46f, center.y + r * 0.18f))
    drawCircle(Color(0xFF9C97B0).copy(alpha = 0.5f), r * 0.19f, Offset(center.x + r * 0.28f, center.y - r * 0.48f))
    drawCircle(Color(0xFF6B6680).copy(alpha = 0.45f), r * 0.10f, Offset(center.x - r * 0.32f, center.y + r * 0.45f))
}

private fun DrawScope.drawVenus(center: Offset, r: Float, pulse: Float) {
    drawGlow(center, r, VenusColor, pulse, 0.38f)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFFE5B8), VenusColor, Color(0xFFD67335)),
            center = Offset(center.x - r * 0.28f, center.y - r * 0.3f),
            radius = r * 1.4f
        ),
        radius = r,
        center = center
    )
    drawOval(
        color = Color(0xFFFFF1CF).copy(alpha = 0.35f),
        topLeft = Offset(center.x - r * 0.8f, center.y - r * 0.56f),
        size = Size(r * 1.45f, r * 0.24f)
    )
    drawOval(
        color = Color(0xFFFFC988).copy(alpha = 0.32f),
        topLeft = Offset(center.x - r * 0.72f, center.y + r * 0.34f),
        size = Size(r * 1.5f, r * 0.22f)
    )
}

private fun DrawScope.drawEarth(center: Offset, r: Float, pulse: Float) {
    drawGlow(center, r, NebulaMint, pulse, 0.38f)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF60B2FF), EarthOcean, Color(0xFF1D4ED8)),
            center = Offset(center.x - r * 0.28f, center.y - r * 0.3f),
            radius = r * 1.45f
        ),
        radius = r,
        center = center
    )
    // Continents
    drawOval(EarthLand, Offset(center.x - r * 0.68f, center.y - r * 0.60f), Size(r * 0.62f, r * 0.42f))
    drawOval(Color(0xFF22C55E), Offset(center.x + r * 0.14f, center.y - r * 0.42f), Size(r * 0.58f, r * 0.46f))
    drawOval(EarthLand, Offset(center.x - r * 0.22f, center.y + r * 0.34f), Size(r * 0.72f, r * 0.38f))
    // Fluffy clouds
    drawOval(Color.White.copy(alpha = 0.72f), Offset(center.x - r * 0.75f, center.y - r * 0.20f), Size(r * 0.52f, r * 0.18f))
    drawOval(Color.White.copy(alpha = 0.68f), Offset(center.x + r * 0.22f, center.y + r * 0.28f), Size(r * 0.56f, r * 0.18f))
}

private fun DrawScope.drawMars(center: Offset, r: Float, pulse: Float) {
    drawGlow(center, r, MarsColor, pulse, 0.34f)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFF9B7A), MarsColor, Color(0xFFB54129)),
            center = Offset(center.x - r * 0.28f, center.y - r * 0.3f),
            radius = r * 1.4f
        ),
        radius = r,
        center = center
    )
    // Polar ice cap
    drawOval(
        color = Color(0xFFFFF5EE).copy(alpha = 0.85f),
        topLeft = Offset(center.x - r * 0.38f, center.y - r * 0.94f),
        size = Size(r * 0.76f, r * 0.22f)
    )
    drawCircle(Color(0xFFBA4930).copy(alpha = 0.45f), r * 0.18f, Offset(center.x + r * 0.42f, center.y - r * 0.22f))
    drawCircle(Color(0xFF9C351E).copy(alpha = 0.38f), r * 0.13f, Offset(center.x - r * 0.46f, center.y + r * 0.34f))
}

private fun DrawScope.drawJupiter(center: Offset, r: Float, pulse: Float) {
    drawGlow(center, r, JupiterColor, pulse, 0.32f)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFBE4C4), JupiterColor, Color(0xFF9E6235)),
            center = Offset(center.x - r * 0.25f, center.y - r * 0.28f),
            radius = r * 1.45f
        ),
        radius = r,
        center = center
    )
    // Caramel bands
    drawOval(Color(0xFFC97B4B).copy(alpha = 0.65f), Offset(center.x - r * 0.88f, center.y - r * 0.56f), Size(r * 1.76f, r * 0.22f))
    drawOval(Color(0xFFFFF1DB).copy(alpha = 0.48f), Offset(center.x - r * 0.95f, center.y - r * 0.34f), Size(r * 1.90f, r * 0.18f))
    drawOval(Color(0xFFB5673B).copy(alpha = 0.55f), Offset(center.x - r * 0.90f, center.y + r * 0.28f), Size(r * 1.80f, r * 0.22f))
    // Great Red Spot
    drawOval(SolarCoral.copy(alpha = 0.9f), Offset(center.x + r * 0.18f, center.y + r * 0.26f), Size(r * 0.44f, r * 0.25f))
}

private fun DrawScope.drawSaturn(center: Offset, r: Float, pulse: Float) {
    drawGlow(center, r, SaturnColor, pulse, 0.35f)
    // Back ring half
    rotate(-18f, pivot = center) {
        drawArc(
            color = Color(0xFFD8B064),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(center.x - r * 1.72f, center.y - r * 0.42f),
            size = Size(r * 3.44f, r * 0.84f),
            style = Stroke(width = r * 0.30f, cap = StrokeCap.Round)
        )
    }
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFFF0C2), SaturnColor, Color(0xFFB5863C)),
            center = Offset(center.x - r * 0.25f, center.y - r * 0.28f),
            radius = r * 1.4f
        ),
        radius = r,
        center = center
    )
    // Soft stripes
    drawOval(Color(0xFFFFF6D6).copy(alpha = 0.38f), Offset(center.x - r * 0.86f, center.y - r * 0.48f), Size(r * 1.72f, r * 0.20f))
    // Front ring half
    rotate(-18f, pivot = center) {
        drawArc(
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFFFFE5A0), Color(0xFF4FD1C5), Color(0xFFFFB088))
            ),
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(center.x - r * 1.72f, center.y - r * 0.42f),
            size = Size(r * 3.44f, r * 0.84f),
            style = Stroke(width = r * 0.28f, cap = StrokeCap.Round)
        )
        drawArc(
            color = CosmicNight.copy(alpha = 0.28f),
            startAngle = 5f,
            sweepAngle = 170f,
            useCenter = false,
            topLeft = Offset(center.x - r * 1.56f, center.y - r * 0.35f),
            size = Size(r * 3.12f, r * 0.70f),
            style = Stroke(width = r * 0.045f)
        )
    }
}

private fun DrawScope.drawUranus(center: Offset, r: Float, pulse: Float) {
    drawGlow(center, r, UranusColor, pulse, 0.36f)
    rotate(74f, pivot = center) {
        drawArc(
            color = Color(0xFFBDF8FF).copy(alpha = 0.75f),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(center.x - r * 1.48f, center.y - r * 0.36f),
            size = Size(r * 2.96f, r * 0.72f),
            style = Stroke(width = r * 0.14f)
        )
    }
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFCFFAFE), UranusColor, Color(0xFF0E96B8)),
            center = Offset(center.x - r * 0.25f, center.y - r * 0.28f),
            radius = r * 1.4f
        ),
        radius = r,
        center = center
    )
    rotate(74f, pivot = center) {
        drawArc(
            color = Color(0xFFE0FCFF).copy(alpha = 0.85f),
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(center.x - r * 1.48f, center.y - r * 0.36f),
            size = Size(r * 2.96f, r * 0.72f),
            style = Stroke(width = r * 0.13f, cap = StrokeCap.Round)
        )
    }
}

private fun DrawScope.drawNeptune(center: Offset, r: Float, pulse: Float) {
    drawGlow(center, r, OrbitViolet, pulse, 0.40f)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF818CF8), NeptuneColor, Color(0xFF28218C)),
            center = Offset(center.x - r * 0.25f, center.y - r * 0.28f),
            radius = r * 1.45f
        ),
        radius = r,
        center = center
    )
    drawOval(Color(0xFF93C5FD).copy(alpha = 0.42f), Offset(center.x - r * 0.82f, center.y - r * 0.48f), Size(r * 1.64f, r * 0.18f))
    drawOval(Color(0xFF38BDF8).copy(alpha = 0.32f), Offset(center.x - r * 0.76f, center.y + r * 0.34f), Size(r * 1.42f, r * 0.16f))
}

private fun DrawScope.drawCuteFace(center: Offset, radius: Float, darkInk: Boolean) {
    val ink = if (darkInk) Color(0xFF2C1B12) else Color(0xFFFFF8EB)
    val eyeOffsetX = radius * 0.30f
    val eyeY = center.y - radius * 0.04f
    val eyeR = (radius * 0.09f).coerceAtLeast(2.2f)

    // Happy blush cheeks
    drawCircle(SolarCoral.copy(alpha = 0.45f), eyeR * 1.4f, Offset(center.x - eyeOffsetX * 1.45f, eyeY + radius * 0.18f))
    drawCircle(SolarCoral.copy(alpha = 0.45f), eyeR * 1.4f, Offset(center.x + eyeOffsetX * 1.45f, eyeY + radius * 0.18f))

    // Eyes
    drawCircle(ink, eyeR, Offset(center.x - eyeOffsetX, eyeY))
    drawCircle(ink, eyeR, Offset(center.x + eyeOffsetX, eyeY))
    if (darkInk) {
        drawCircle(Color.White.copy(alpha = 0.9f), eyeR * 0.36f, Offset(center.x - eyeOffsetX - eyeR * 0.25f, eyeY - eyeR * 0.25f))
        drawCircle(Color.White.copy(alpha = 0.9f), eyeR * 0.36f, Offset(center.x + eyeOffsetX - eyeR * 0.25f, eyeY - eyeR * 0.25f))
    }

    // Gentle smile arc
    drawArc(
        color = ink,
        startAngle = 18f,
        sweepAngle = 144f,
        useCenter = false,
        topLeft = Offset(center.x - radius * 0.22f, eyeY + radius * 0.02f),
        size = Size(radius * 0.44f, radius * 0.32f),
        style = Stroke(width = (radius * 0.065f).coerceAtLeast(1.8f), cap = StrokeCap.Round)
    )
}
