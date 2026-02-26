package com.nsk.whiteboard.ui.theme.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoFixOff
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Redo
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun WhiteboardToolbar(
    isEraser: Boolean,
    onDrawClick: () -> Unit,
    onEraserClick: () -> Unit,
    onUndoClick: () -> Unit,
    onRedoClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .padding(12.dp)
            .background(Color(0xFF1E1E1E), RoundedCornerShape(24.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        ToolButton(
            selected = !isEraser,
            icon = Icons.Default.Brush,
            onClick = onDrawClick
        )

        ToolButton(
            selected = isEraser,
            icon = Icons.Default.AutoFixOff,
            onClick = onEraserClick
        )

        ToolButton(
            selected = false,
            icon = Icons.Default.Undo,
            onClick = onUndoClick
        )

        ToolButton(
            selected = false,
            icon = Icons.Default.Redo,
            onClick = onRedoClick
        )
    }
}

@Composable
fun ToolButton(
    selected: Boolean,
    icon: ImageVector,
    onClick: () -> Unit
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .padding(4.dp)
            .size(40.dp)
            .background(
                if (selected) Color.White else Color.Transparent,
                shape = CircleShape
            )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected) Color.Black else Color.White
        )
    }
}