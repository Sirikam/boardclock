package com.example.boardclock.ui.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.boardclock.model.GamePhase
import com.example.boardclock.model.PhaseType
import com.example.boardclock.model.TurnOrder

@Composable
fun PhaseSettingsMenu(
    expanded: Boolean,
    onDismiss: () -> Unit,
    phase: GamePhase,
    onUpdate: (GamePhase) -> Unit,
    onDelete: (() -> Unit)? = null
) {

    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismiss
    ) {
        Text(
            "Phase Type",
            modifier = Modifier.padding(horizontal = 1.dp, vertical = 1.dp)
        )

        EnumSelectorRow(
            options = PhaseType.entries,
            selected = phase.type,
            onSelected = {
                onUpdate(phase.copy(type = it))
            }
        )

        HorizontalDivider()

        Text(
            "Turn Order",
            modifier = Modifier.padding(horizontal = 1.dp, vertical = 1.dp)
        )

        EnumSelectorRow(
            options = TurnOrder.entries,
            selected = phase.turnOrder,
            onSelected = {
                onUpdate(phase.copy(turnOrder = it))
            }
        )

        HorizontalDivider()

        Text(
            "Turns per Phase",
            modifier = Modifier.padding(horizontal = 1.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(1.dp),
            modifier = Modifier.padding(1.dp)
        ) {

            IconButton(
                onClick = {
                    if (phase.turnsPerPhase > 1)
                        onUpdate(
                            phase.copy(
                                turnsPerPhase = phase.turnsPerPhase - 1
                            )
                        )
                }
            ) {
                Text("-")
            }

            Text(
                phase.turnsPerPhase.toString(),
                style = MaterialTheme.typography.bodyLarge
            )

            IconButton(
                onClick = {
                    onUpdate(
                        phase.copy(
                            turnsPerPhase = phase.turnsPerPhase + 1
                        )
                    )
                }
            ) {
                Text("+")
            }
        }

        HorizontalDivider()

        DropdownMenuItem(
            text = { Text("Reset Phase Settings") },
            onClick = {
                onUpdate(
                    phase.copy(
                        type = PhaseType.TIMER,
                        turnOrder = TurnOrder.ASCENDING
                    )
                )
                onDismiss()
            }
        )

        if (onDelete != null) {

            DropdownMenuItem(
                text = { Text("Delete Phase") },
                onClick = {
                    onDelete()
                    onDismiss()
                }
            )
        }
    }
}