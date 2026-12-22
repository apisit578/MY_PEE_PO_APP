package com.example.mypeepoapp.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import com.example.mypeepoapp.model.PeepoFlavor

@Composable
fun PeepoCupView(
    flavor: PeepoFlavor,
    isLidPeeled: Boolean,
    isPeeling: Boolean,
    peelTrigger: Int,
    onPeelClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scaleAnim = remember { Animatable(1f) }
    val lidPeelAnim = remember { Animatable(if (isLidPeeled) 1f else 0f) }

    LaunchedEffect(peelTrigger) {
        if (peelTrigger > 0) {
            scaleAnim.animateTo(
                targetValue = 1.15f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
            scaleAnim.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
        }
    }

    LaunchedEffect(isLidPeeled) {
        lidPeelAnim.animateTo(
            targetValue = if (isLidPeeled) 1f else 0f,
            animationSpec = tween(durationMillis = 400, easing = FastOutSlowInEasing)
        )
    }

    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1.2f)
            .scale(scaleAnim.value)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onPeelClick
            )
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val width = size.width
            val height = size.height

            val cupTopWidth = width * 0.65f
            val cupBottomWidth = width * 0.45f
            val cupHeight = height * 0.55f

            val centerX = width / 2f
            val topY = height * 0.28f
            val bottomY = topY + cupHeight

            val topLeftX = centerX - cupTopWidth / 2f
            val topRightX = centerX + cupTopWidth / 2f
            val bottomLeftX = centerX - cupBottomWidth / 2f
            val bottomRightX = centerX + cupBottomWidth / 2f

            // 1. Draw Drop Shadow
            drawOval(
                brush = Brush.radialGradient(
                    colors = listOf(Color.Black.copy(alpha = 0.25f), Color.Transparent),
                    center = Offset(centerX, bottomY + 20f),
                    radius = cupBottomWidth * 0.9f
                ),
                topLeft = Offset(centerX - cupBottomWidth * 0.9f, bottomY + 5f),
                size = Size(cupBottomWidth * 1.8f, 35f)
            )

            // 2. Draw Trapezoid Cup Body (Peepo Plastic Container)
            val cupPath = Path().apply {
                moveTo(topLeftX, topY)
                lineTo(topRightX, topY)
                quadraticTo(
                    topRightX + 10f, bottomY - 10f,
                    bottomRightX, bottomY
                )
                lineTo(bottomLeftX, bottomY)
                quadraticTo(
                    topLeftX - 10f, bottomY - 10f,
                    topLeftX, topY
                )
                close()
            }

            // Gradient for Jelly inside Plastic Cup
            val jellyGradient = Brush.verticalGradient(
                colors = listOf(
                    flavor.secondaryColor,
                    flavor.primaryColor,
                    flavor.primaryColor.copy(alpha = 0.85f)
                ),
                startY = topY,
                endY = bottomY
            )

            drawPath(
                path = cupPath,
                brush = jellyGradient
            )

            // Inner Jelly Shine Highlight
            val shinePath = Path().apply {
                moveTo(topLeftX + 15f, topY + 10f)
                lineTo(topLeftX + 35f, topY + 10f)
                lineTo(bottomLeftX + 25f, bottomY - 15f)
                lineTo(bottomLeftX + 15f, bottomY - 15f)
                close()
            }
            drawPath(
                path = shinePath,
                color = Color.White.copy(alpha = 0.35f)
            )

            // Plastic Cup Outline & Ribs
            drawPath(
                path = cupPath,
                color = Color.White.copy(alpha = 0.4f),
                style = Stroke(width = 4f)
            )

            // Ribbed lines on Plastic Cup (Signature Peepo Texture)
            val ribCount = 4
            for (i in 1..ribCount) {
                val ratio = i.toFloat() / (ribCount + 1)
                val ribY = topY + cupHeight * ratio
                val leftX = topLeftX + (bottomLeftX - topLeftX) * ratio
                val rightX = topRightX + (bottomRightX - topRightX) * ratio

                drawLine(
                    color = Color.White.copy(alpha = 0.25f),
                    start = Offset(leftX + 8f, ribY),
                    end = Offset(rightX - 8f, ribY),
                    strokeWidth = 3f
                )
            }

            // 3. Draw Top Rim Flange
            val rimHeight = 22f
            val rimWidth = cupTopWidth + 30f
            val rimLeft = centerX - rimWidth / 2f
            val rimTop = topY - rimHeight / 2f

            drawRoundRect(
                color = Color.White.copy(alpha = 0.85f),
                topLeft = Offset(rimLeft, rimTop),
                size = Size(rimWidth, rimHeight),
                cornerRadius = CornerRadius(10f, 10f)
            )

            drawRoundRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        flavor.primaryColor.copy(alpha = 0.6f),
                        Color.White.copy(alpha = 0.9f),
                        flavor.primaryColor.copy(alpha = 0.6f)
                    )
                ),
                topLeft = Offset(rimLeft, rimTop),
                size = Size(rimWidth, rimHeight),
                cornerRadius = CornerRadius(10f, 10f)
            )

            // 4. Draw Aluminum Foil Lid / Peeling animation
            val peelProgress = lidPeelAnim.value
            if (peelProgress < 1f) {
                // Lid is attached or partly peeled back
                val lidWidth = rimWidth + 10f
                val lidHeight = 28f
                val lidLeft = centerX - lidWidth / 2f
                val lidTop = rimTop - 6f

                // Draw Shiny Foil Lid
                val lidFoilBrush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFFFE082),
                        flavor.primaryColor,
                        Color(0xFFFFF9C4),
                        flavor.secondaryColor,
                        Color(0xFFFFD54F)
                    ),
                    start = Offset(lidLeft, lidTop),
                    end = Offset(lidLeft + lidWidth, lidTop + lidHeight)
                )

                if (peelProgress > 0f) {
                    // Curved peeled lid
                    val peeledPath = Path().apply {
                        moveTo(lidLeft + (lidWidth * peelProgress), lidTop)
                        lineTo(lidLeft + lidWidth, lidTop)
                        quadraticTo(
                            lidLeft + lidWidth + 20f, lidTop - 30f * peelProgress,
                            lidLeft + lidWidth - (30f * peelProgress), lidTop - (50f * peelProgress)
                        )
                        lineTo(lidLeft + (lidWidth * peelProgress), lidTop - (30f * peelProgress))
                        close()
                    }

                    // Remaining lid on cup
                    drawRoundRect(
                        brush = lidFoilBrush,
                        topLeft = Offset(lidLeft, lidTop),
                        size = Size(lidWidth * (1f - peelProgress * 0.7f), lidHeight),
                        cornerRadius = CornerRadius(12f, 12f)
                    )

                    // Peeled back flap
                    drawPath(
                        path = peeledPath,
                        color = Color.LightGray
                    )
                } else {
                    // Full Lid intact
                    drawRoundRect(
                        brush = lidFoilBrush,
                        topLeft = Offset(lidLeft, lidTop),
                        size = Size(lidWidth, lidHeight),
                        cornerRadius = CornerRadius(14f, 14f)
                    )

                    // Pull Tab on side
                    val tabPath = Path().apply {
                        moveTo(lidLeft + lidWidth - 4f, lidTop + 4f)
                        lineTo(lidLeft + lidWidth + 24f, lidTop - 8f)
                        lineTo(lidLeft + lidWidth + 18f, lidTop + 24f)
                        close()
                    }
                    drawPath(
                        path = tabPath,
                        color = Color(0xFFFFD700)
                    )
                    drawPath(
                        path = tabPath,
                        color = Color(0xFFFF8F00),
                        style = Stroke(width = 3f)
                    )
                }
            } else {
                // Fully peeled top view - Open Jelly Surface shiny effect
                val openSurfacePath = Path().apply {
                    addOval(
                        androidx.compose.ui.geometry.Rect(
                            left = rimLeft + 5f,
                            top = rimTop - 5f,
                            right = rimLeft + rimWidth - 5f,
                            bottom = rimTop + rimHeight + 5f
                        )
                    )
                }

                drawPath(
                    path = openSurfacePath,
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.8f),
                            flavor.secondaryColor,
                            flavor.primaryColor
                        ),
                        center = Offset(centerX, rimTop + rimHeight / 2f),
                        radius = rimWidth / 2f
                    )
                )

                // Sparkle highlights on opened jelly
                drawCircle(
                    color = Color.White.copy(alpha = 0.9f),
                    radius = 8f,
                    center = Offset(centerX - 30f, rimTop + 5f)
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.7f),
                    radius = 5f,
                    center = Offset(centerX + 25f, rimTop + 8f)
                )
            }
        }
    }
}
