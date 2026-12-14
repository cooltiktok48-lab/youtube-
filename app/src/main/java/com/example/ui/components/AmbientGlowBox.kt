package com.example.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.viewmodel.AmbientSettings

@Composable
fun AmbientGlowBox(
    modifier: Modifier = Modifier,
    colors: List<Color> = listOf(Color(0xFFFF1744), Color(0xFF651FFF), Color(0xFF00E5FF)),
    settings: AmbientSettings = AmbientSettings(),
    content: @Composable BoxScope.() -> Unit
) {
    Box(modifier = modifier) {
        if (settings.isEnabled) {
            val infiniteTransition = rememberInfiniteTransition(label = "ambient_pulse_tv")
            val pulseScale by infiniteTransition.animateFloat(
                initialValue = 1.05f,
                targetValue = 1.15f,
                animationSpec = infiniteRepeatable(
                    animation = tween(2000, easing = androidx.compose.animation.core.FastOutSlowInEasing),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "scale_pulse_tv"
            )

            val alphaAnim by infiniteTransition.animateFloat(
                initialValue = (settings.intensity * 0.85f).coerceIn(0f, 1f),
                targetValue = 1.0f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1500, easing = androidx.compose.animation.core.FastOutSlowInEasing),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "alpha_pulse_tv"
            )

            // Ultra-vibrant Primary Outer Glow (fills side panels brilliantly like YouTube TV ambient lighting)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .scale(pulseScale * 1.25f) // Expanded scale instead of negative padding
                    .blur((settings.blurRadius * 1.5f).dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                colors.first().copy(alpha = alphaAnim),
                                colors.getOrElse(1) { colors.last() }.copy(alpha = alphaAnim * 0.9f),
                                colors.last().copy(alpha = alphaAnim * 0.7f),
                                Color.Transparent
                            )
                        ),
                        shape = RoundedCornerShape(32.dp)
                    )
            )

            // Secondary Left & Right Side Neon Glow Bleed
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .scale(1.15f)
                    .blur((settings.blurRadius * 1.0f).dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                colors.first().copy(alpha = alphaAnim),
                                Color.Transparent,
                                colors.last().copy(alpha = alphaAnim)
                            )
                        ),
                        shape = RoundedCornerShape(24.dp)
                    )
            )

            // Inner Rim Glow
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(2.dp)
                    .blur((settings.blurRadius * 0.4f).dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                colors.first().copy(alpha = alphaAnim),
                                colors.last().copy(alpha = alphaAnim)
                            )
                        ),
                        shape = RoundedCornerShape(20.dp)
                    )
            )
        }

        content()
    }
}
