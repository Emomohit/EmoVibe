/*
 * EMOVibes Project (2026)
 * Licensed Under GPL-3.0
 */

package com.mohit.emovibes.ui.component

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object LiquidGlassDefaults {
    val DefaultCornerRadius: Dp = 24.dp
    val PillCornerRadius: Dp = 32.dp
    val GlassBorderWidth: Dp = 1.dp

    @Composable
    fun glassContainerColor(pureBlack: Boolean = false): Color {
        val baseColor = if (pureBlack) Color.Black else MaterialTheme.colorScheme.surfaceContainerHigh
        return baseColor.copy(alpha = if (pureBlack) 0.65f else 0.75f)
    }

    @Composable
    fun glassBorderColor(): Color {
        return MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
    }

    @Composable
    fun glassHighlightBrush(): Brush {
        val baseOnSurface = MaterialTheme.colorScheme.onSurface
        return Brush.linearGradient(
            colors = listOf(
                baseOnSurface.copy(alpha = 0.15f),
                baseOnSurface.copy(alpha = 0.03f),
                Color.Transparent
            )
        )
    }
}

@Composable
fun LiquidGlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(LiquidGlassDefaults.DefaultCornerRadius),
    containerColor: Color = LiquidGlassDefaults.glassContainerColor(),
    borderColor: Color = LiquidGlassDefaults.glassBorderColor(),
    borderWidth: Dp = LiquidGlassDefaults.GlassBorderWidth,
    shadowElevation: Dp = 6.dp,
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && onClick != null) 0.97f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "glassScale"
    )

    val shadowColor = MaterialTheme.colorScheme.scrim.copy(alpha = 0.25f)

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = shadowElevation,
                shape = shape,
                ambientColor = shadowColor,
                spotColor = shadowColor
            )
            .clip(shape)
            .background(color = containerColor)
            .border(
                border = BorderStroke(borderWidth, borderColor),
                shape = shape
            )
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        enabled = enabled,
                        onClick = onClick
                    )
                } else Modifier
            ),
        content = content
    )
}

@Composable
fun Modifier.liquidGlassStyle(
    shape: Shape = RoundedCornerShape(LiquidGlassDefaults.DefaultCornerRadius),
    containerColor: Color = LiquidGlassDefaults.glassContainerColor(),
    borderColor: Color = LiquidGlassDefaults.glassBorderColor(),
    borderWidth: Dp = LiquidGlassDefaults.GlassBorderWidth,
): Modifier {
    return this
        .clip(shape)
        .background(containerColor)
        .border(BorderStroke(borderWidth, borderColor), shape)
}
