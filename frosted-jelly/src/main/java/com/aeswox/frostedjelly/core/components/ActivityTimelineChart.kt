package com.aeswox.frostedjelly.core.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aeswox.frostedjelly.core.theme.FrostedSpacing

data class FrostedChartEntry(
    val label: String,
    val value: Long,
)

@Composable
fun FrostedActivityTimelineChart(
    entries: List<FrostedChartEntry>,
    rangeLabel: String,
    modifier: Modifier = Modifier,
    animationKey: Any = rangeLabel,
) {
    val maxMinutes = entries.maxOfOrNull { it.value }?.takeIf { it > 0L } ?: 1L
    val accessibleSummary = if (entries.isEmpty()) {
        "$rangeLabel activity: no data"
    } else {
        "$rangeLabel activity: " + entries.joinToString { "${it.label}, ${it.value} minutes" }
    }
    val animatedProgress = remember(animationKey) { Animatable(0f) }

    LaunchedEffect(animationKey) {
        animatedProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 1000,
                easing = FastOutSlowInEasing,
            ),
        )
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Activity Timeline",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                ),
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = rangeLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(modifier = Modifier.height(FrostedSpacing.md))

        FrostedQuietCard(
            modifier = Modifier
                .fillMaxWidth()
                .height(256.dp)
                .clearAndSetSemantics {
                    contentDescription = accessibleSummary
                },
            contentPadding = PaddingValues(FrostedSpacing.pageGutter),
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val spacing = FrostedSpacing.xs
                val itemCount = entries.size
                if (itemCount == 0) return@BoxWithConstraints

                val itemWidth = if (itemCount <= 7) {
                    (maxWidth - spacing * (itemCount - 1)) / itemCount
                } else {
                    val minItemWidth = FrostedSpacing.xxl
                    val requiredWidth = (minItemWidth + spacing) * itemCount - spacing
                    if (requiredWidth > maxWidth) {
                        minItemWidth
                    } else {
                        (maxWidth - spacing * (itemCount - 1)) / itemCount
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(spacing),
                    verticalAlignment = Alignment.Bottom,
                ) {
                    entries.forEach { entry ->
                        val heightFraction = (
                            (entry.value.toFloat() / maxMinutes).coerceIn(0.04f, 1f) *
                                animatedProgress.value
                            )
                        val opacity = (heightFraction * 0.85f + 0.15f).coerceIn(0.15f, 1f)

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Bottom,
                            modifier = Modifier
                                .width(itemWidth)
                                .fillMaxHeight(),
                        ) {
                            Box(
                                contentAlignment = Alignment.BottomCenter,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth(),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(0.6f)
                                        .fillMaxHeight(heightFraction)
                                        .clip(RoundedCornerShape(50))
                                        .background(
                                            MaterialTheme.colorScheme.onSurface.copy(alpha = opacity),
                                        ),
                                )
                            }
                            Spacer(modifier = Modifier.height(FrostedSpacing.xs))
                            Text(
                                text = entry.label,
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        }
    }
}
