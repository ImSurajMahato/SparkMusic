package com.pearlspark.sparkmusic.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable

/**
 * Spark Music's glass card treatment: a translucent card fill that deepens toward the bottom,
 * clipped to a generous radius, with a hairline border lifted toward white so it reads as glass
 * on both the light and dark palettes.
 */
@Composable
internal fun Modifier.glassCard(shape: Shape = RoundedCornerShape(DesignSpacing.SettingsCardCorner)): Modifier =
    clip(shape)
        .background(
            Brush.verticalGradient(
                listOf(DesignColors.SettingsCard.copy(alpha = 0.6f), DesignColors.SettingsCard),
            ),
            shape,
        )
        .border(1.dp, lerp(DesignColors.SettingsCard, Color.White, 0.35f), shape)
