package com.nsk.whiteboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import com.nsk.whiteboard.data.model.DrawStroke
import com.nsk.whiteboard.ui.theme.WhiteBoardTheme
import com.nsk.whiteboard.ui.theme.view.WhiteboardScreen
import com.nsk.whiteboard.ui.theme.viewModel.WhiteboardViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: WhiteboardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WhiteBoardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier, viewModel : WhiteboardViewModel) {
    WhiteboardScreen(viewModel = viewModel)
}



/*
@Composable
fun WhiteboardScreen() {

    var currentPoints by remember { mutableStateOf(listOf<Offset>()) }
    var drawStrokes by remember { mutableStateOf(listOf<DrawStroke>()) }

    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { offset ->
                        currentPoints = listOf(offset)
                    },
                    onDrag = { change, _ ->
                        currentPoints = currentPoints + change.position
                    },
                    onDragEnd = {
                        drawStrokes = (drawStrokes + DrawStroke(
                            points = currentPoints,
                            color = Color.Black,
                            width = 8f
                        ))
                        currentPoints = emptyList()
                    }
                )
            }
    ) {

        drawStrokes.forEach { stroke ->
            drawPath(
                path = createSmoothPath(stroke.points),
                color = stroke.color,
                style = Stroke(width = stroke.width)
            )
        }

        drawPath(
            path = createSmoothPath(currentPoints),
            color = Color.Black,
            style = Stroke(width = 8f)
        )
    }
}

fun createPath(points: List<Offset>): Path {
    return Path().apply {
        if (points.isNotEmpty()) {
            moveTo(points.first().x, points.first().y)
            for (point in points.drop(1)) {
                lineTo(point.x, point.y)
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
}*/
