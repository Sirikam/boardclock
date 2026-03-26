package com.example.boardclock.ui.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.boardclock.model.GamePhase
import com.example.boardclock.model.GameRuleset

@Composable
fun PhaseEditor(
    phase: GamePhase,
    onUpdate: (GamePhase) -> Unit,
    modifier: Modifier = Modifier,
    dragHandle: (@Composable () -> Unit)? = null,
    onDelete: (() -> Unit)? = null
) {

    var menuExpanded by remember { mutableStateOf(false) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
    ) {

        // Drag handle (optional)
        dragHandle?.invoke()

        // Phase name input
        TextField(
            value = phase.name,
            onValueChange = { newName ->
                onUpdate(phase.copy(name = newName))
            },
            modifier = Modifier.weight(1f),
            singleLine = true
        )


        Spacer(Modifier.width(2.dp))

        // Gear button
        IconButton(
            onClick = { menuExpanded = true }
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Phase Settings"
            )
        }

        PhaseSettingsMenu(
            expanded = menuExpanded,
            onDismiss = { menuExpanded = false },
            phase = phase,
            onUpdate = onUpdate,
            onDelete = onDelete
        )
    }
}