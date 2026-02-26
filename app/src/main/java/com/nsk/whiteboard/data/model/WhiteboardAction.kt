package com.nsk.whiteboard.data.model

sealed class WhiteboardAction {

    data class AddStroke(val stroke: DrawStroke) : WhiteboardAction()

    data class RemoveStroke(val stroke: DrawStroke) : WhiteboardAction()
}