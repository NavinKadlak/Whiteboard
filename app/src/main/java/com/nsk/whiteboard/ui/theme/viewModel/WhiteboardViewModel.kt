package com.nsk.whiteboard.ui.theme.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.nsk.whiteboard.data.model.DrawStroke
import com.nsk.whiteboard.data.model.WhiteboardAction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class WhiteboardViewModel : ViewModel() {

    private val _strokes = MutableStateFlow<List<DrawStroke>>(emptyList())
    val strokes = _strokes.asStateFlow()

    private val currentPoints = mutableListOf<Offset>()

    private val undoStack = ArrayDeque<WhiteboardAction>()
    private val redoStack = ArrayDeque<WhiteboardAction>()

    var isEraserMode by mutableStateOf(false)
        private set

    fun toggleEraser(enabled: Boolean) {
        isEraserMode = enabled
    }
    fun startStroke(point: Offset) {
        currentPoints.clear()
        currentPoints.add(point)
    }

    fun addPoint(point: Offset) {
        currentPoints.add(point)
    }

    fun endStroke(color: Color, strokeWidth: Float) {
        if (currentPoints.isNotEmpty()) {

            val stroke = DrawStroke(
                points = currentPoints.toList(),
                color = color,
                width = strokeWidth
            )

            _strokes.value = _strokes.value + stroke

            undoStack.addLast(WhiteboardAction.AddStroke(stroke))
            redoStack.clear()
        }
    }

    fun eraseAt(point: Offset, radius: Float = 50f) {
        val target = _strokes.value.firstOrNull { stroke ->
            stroke.points.any {
                (it - point).getDistance() <= radius
            }
        }

        target?.let {
            _strokes.value = _strokes.value - it
        }
    }

    // ---------------- UNDO ----------------

    fun undo() {
        if (undoStack.isEmpty()) return

        val action = undoStack.removeLast()

        when (action) {
            is WhiteboardAction.AddStroke -> {
                _strokes.value = _strokes.value.filter { it.id != action.stroke.id }
            }
            is WhiteboardAction.RemoveStroke -> {
                _strokes.value = _strokes.value + action.stroke
            }
        }

        redoStack.addLast(action)
    }

    // ---------------- REDO ----------------

    fun redo() {
        if (redoStack.isEmpty()) return

        val action = redoStack.removeLast()

        when (action) {
            is WhiteboardAction.AddStroke -> {
                _strokes.value = _strokes.value + action.stroke
            }
            is WhiteboardAction.RemoveStroke -> {
                _strokes.value = _strokes.value.filter { it.id != action.stroke.id }
            }
        }

        undoStack.addLast(action)
    }

}