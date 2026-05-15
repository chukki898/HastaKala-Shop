package com.hastakala.shop.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.hastakala.shop.domain.LabeledCount
import com.hastakala.shop.ui.theme.Surface1
import com.hastakala.shop.ui.theme.Surface2
import kotlin.math.max

@Composable
fun PieChartCard(
    title: String,
    items: List<LabeledCount>,
    colors: List<Color>,
    modifier: Modifier = Modifier,
) {
    val total = items.sumOf { it.count }.coerceAtLeast(1)
    val progress by animateFloatAsState(
        targetValue = if (items.isEmpty()) 0f else 1f,
        animationSpec = tween(700, easing = FastOutSlowInEasing),
        label = "pieProgress",
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Surface1),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
    ) {
        Column(Modifier.fillMaxWidth()) {
            Text(
                title,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(16.dp),
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Canvas(modifier = Modifier.size(140.dp)) {
                    val stroke = Stroke(width = 22.dp.toPx(), cap = StrokeCap.Round)
                    val diameter = size.minDimension
                    val chartSize = Size(diameter, diameter)
                    val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)

                    if (items.isEmpty()) {
                        drawArc(
                            color = Surface2,
                            startAngle = -90f,
                            sweepAngle = 360f,
                            useCenter = false,
                            topLeft = topLeft,
                            size = chartSize,
                            style = stroke,
                        )
                        return@Canvas
                    }

                    var startAngle = -90f
                    items.forEachIndexed { idx, item ->
                        val sweep = (item.count / total.toFloat()) * 360f * progress
                        val color = colors[idx % colors.size]
                        drawArc(
                            color = color,
                            startAngle = startAngle,
                            sweepAngle = sweep,
                            useCenter = false,
                            topLeft = topLeft,
                            size = chartSize,
                            style = stroke,
                        )
                        startAngle += sweep
                    }
                }

                Spacer(Modifier.width(14.dp))

                Column(Modifier.weight(1f)) {
                    if (items.isEmpty()) {
                        Text("No data yet", style = MaterialTheme.typography.bodyMedium)
                    } else {
                        items.take(4).forEachIndexed { idx, item ->
                            LegendRow(
                                label = item.label,
                                value = "${item.count} (${item.percentage}%)",
                                color = colors[idx % colors.size],
                            )
                            Spacer(Modifier.height(8.dp))
                        }
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
fun BarChartCard(
    title: String,
    items: List<LabeledCount>,
    colors: List<Color>,
    modifier: Modifier = Modifier,
) {
    val progress by animateFloatAsState(
        targetValue = if (items.isEmpty()) 0f else 1f,
        animationSpec = tween(650, easing = FastOutSlowInEasing),
        label = "barProgress",
    )
    val maxCount = max(1, items.maxOfOrNull { it.count } ?: 1)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Surface1),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
    ) {
        Column(Modifier.fillMaxWidth()) {
            Text(
                title,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(16.dp),
            )
            if (items.isEmpty()) {
                Text(
                    "No sales yet — add your first sale to see analytics.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(horizontal = 16.dp),
                )
                Spacer(Modifier.height(18.dp))
            } else {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .padding(horizontal = 16.dp),
                ) {
                    val barCount = items.take(6).size
                    val gap = 12.dp.toPx()
                    val totalGap = gap * (barCount - 1).coerceAtLeast(0)
                    val barWidth = ((size.width - totalGap) / barCount).coerceAtLeast(8.dp.toPx())
                    val baseY = size.height

                    items.take(6).forEachIndexed { idx, item ->
                        val x = idx * (barWidth + gap)
                        val height = (item.count / maxCount.toFloat()) * size.height * progress
                        val color = colors[idx % colors.size]
                        drawRoundRect(
                            color = color,
                            topLeft = Offset(x, baseY - height),
                            size = Size(barWidth, height),
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(18.dp.toPx(), 18.dp.toPx()),
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                ) {
                    items.take(3).forEachIndexed { idx, item ->
                        if (idx > 0) Spacer(Modifier.width(10.dp))
                        Surface(
                            color = Surface2,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Column(Modifier.padding(10.dp)) {
                                Text(item.label, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text("${item.count} (${item.percentage}%)", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun LegendRow(label: String, value: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(RoundedCornerShape(3.dp)),
        ) {
            Canvas(modifier = Modifier.matchParentSize()) {
                drawRect(color)
            }
        }
        Spacer(Modifier.width(10.dp))
        Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}

