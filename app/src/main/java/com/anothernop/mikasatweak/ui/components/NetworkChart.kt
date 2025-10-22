package com.anothernop.mikasatweak.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp

@Composable
fun NetworkChart(
    modifier: Modifier = Modifier,
    downloadSpeed: Long,
    uploadSpeed: Long,
    isMonitoring: Boolean
) {
    val downloadData = remember { mutableListOf<Float>() }
    val uploadData = remember { mutableListOf<Float>() }
    
    val animatedDownloadSpeed by animateFloatAsState(
        targetValue = downloadSpeed.toFloat() / 1000f,
        animationSpec = tween(300),
        label = "animatedDownload"
    )
    
    val animatedUploadSpeed by animateFloatAsState(
        targetValue = uploadSpeed.toFloat() / 1000f,
        animationSpec = tween(300),
        label = "animatedUpload"
    )

    LaunchedEffect(downloadSpeed, uploadSpeed, isMonitoring) {
        if (isMonitoring) {
            downloadData.add(animatedDownloadSpeed)
            uploadData.add(animatedUploadSpeed)
            
            if (downloadData.size > 30) {
                downloadData.removeAt(0)
            }
            if (uploadData.size > 30) {
                uploadData.removeAt(0)
            }
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (downloadData.isNotEmpty() || uploadData.isNotEmpty()) {
            Canvas(
                modifier = Modifier.fillMaxSize()
            ) {
                val width = size.width
                val height = size.height
                val padding = 16.dp.toPx()
                
                // Draw grid lines
                drawGridLines(width, height, padding)
                
                // Draw download line
                if (downloadData.isNotEmpty()) {
                    drawLineChart(
                        data = downloadData,
                        color = Color(0xFF4CAF50),
                        width = width,
                        height = height,
                        padding = padding
                    )
                }
                
                // Draw upload line
                if (uploadData.isNotEmpty()) {
                    drawLineChart(
                        data = uploadData,
                        color = Color(0xFF2196F3),
                        width = width,
                        height = height,
                        padding = padding
                    )
                }
            }
        } else {
            Text(
                text = "Start monitoring to see network activity",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun DrawScope.drawLineChart(
    data: List<Float>,
    color: Color,
    width: Float,
    height: Float,
    padding: Float
) {
    if (data.size < 2) return
    
    val path = Path()
    val xStep = (width - 2 * padding) / (data.size - 1)
    val maxValue = data.maxOrNull() ?: 1f
    
    data.forEachIndexed { index, value ->
        val x = padding + index * xStep
        val y = height - padding - (value / maxValue) * (height - 2 * padding)
        
        if (index == 0) {
            path.moveTo(x, y)
        } else {
            path.lineTo(x, y)
        }
    }
    
    drawPath(
        path = path,
        color = color,
        style = androidx.compose.ui.graphics.drawscope.Stroke(
            width = 3.dp.toPx()
        )
    )
}

private fun DrawScope.drawGridLines(
    width: Float,
    height: Float,
    padding: Float
) {
    val gridColor = Color.Gray.copy(alpha = 0.3f)
    val strokeWidth = 1.dp.toPx()
    
    // Horizontal lines
    for (i in 0..4) {
        val y = padding + i * (height - 2 * padding) / 4
        drawLine(
            color = gridColor,
            start = Offset(padding, y),
            end = Offset(width - padding, y),
            strokeWidth = strokeWidth
        )
    }
    
    // Vertical lines
    for (i in 0..6) {
        val x = padding + i * (width - 2 * padding) / 6
        drawLine(
            color = gridColor,
            start = Offset(x, padding),
            end = Offset(x, height - padding),
            strokeWidth = strokeWidth
        )
    }
}