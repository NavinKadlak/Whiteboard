package com.nsk.whiteboard.ui.theme.view

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.nsk.whiteboard.ui.theme.viewModel.WhiteboardViewModel

@Composable
fun WhiteboardScreen(viewModel: WhiteboardViewModel) {

    val strokes by viewModel.strokes.collectAsState()

    var currentColor by remember { mutableStateOf(Color.Black) }
    var strokeWidth by remember { mutableStateOf(8f) }

    Column {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { viewModel.undo() }) {
            Text("Undo")
        }

            Button(onClick = { viewModel.redo() }) {
                Text("Redo")
            }
            Button(onClick = {
                viewModel.setEraserMode(false)
            }) {
                Text("Draw")
            }

            Button(onClick = {
                viewModel.setEraserMode(true)
            }) {
                Text("Eraser")
            }
        }

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .pointerInput(viewModel.isEraserMode) {

                    detectDragGestures(
                        onDragStart = { offset ->
                            if (!viewModel.isEraserMode) {
                                viewModel.startStroke(offset)
                            } else {
                                viewModel.eraseAt(offset)
                            }
                        },
                        onDrag = { change, _ ->
                            if (!viewModel.isEraserMode) {
                                viewModel.addPoint(change.position)
                            } else {
                                viewModel.eraseAt(change.position)
                            }
                        },
                        onDragEnd = {
                            if (!viewModel.isEraserMode) {
                                viewModel.endStroke(currentColor, strokeWidth)
                            }
                        }
                    )
                }
        ) {

            strokes.forEach { stroke ->
                drawPath(
                    path = createSmoothPath(stroke.points),
                    color = stroke.color,
                    style = Stroke(
                        width = stroke.width
                    )
                )
            }
        }
    }
}

fun createSmoothPath(points: List<Offset>): Path {
    return Path().apply {

        if (points.isEmpty()) return@apply

        moveTo(points.first().x, points.first().y)

        var previousPoint = points.first()

        for (i in 1 until points.size) {
            val currentPoint = points[i]

            val midPoint = Offset(
                (previousPoint.x + currentPoint.x) / 2,
                (previousPoint.y + currentPoint.y) / 2
            )

            quadraticTo(
                previousPoint.x,
                previousPoint.y,
                midPoint.x,
                midPoint.y
            )

            previousPoint = currentPoint
        }
    }
}