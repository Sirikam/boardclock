package com.example.boardclock.ui.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DragHandle
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.boardclock.model.GamePhase
import com.example.boardclock.model.GameRuleset
import com.example.boardclock.model.PhaseType
import com.example.boardclock.model.TurnOrder
import com.example.boardclock.ui.setup.PhaseEditor

@Composable
fun AdvancedRulesetScreen(
    ruleset: GameRuleset,
    onSave: (GameRuleset) -> Unit
) {

    // Editable ruleset name
    var rulesetName by remember { mutableStateOf(ruleset.name) }

    var phases by remember {
        mutableStateOf(ruleset.phases.toMutableList())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        // Ruleset name input
        TextField(
            value = rulesetName,
            onValueChange = { rulesetName = it },
            label = { Text("Ruleset Name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        // Scrollable list of phases
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(phases, key = { it.name }) { phase ->
                PhaseEditor(
                    phase = phase,
                    onUpdate = { updatedPhase ->
                        // Replace the phase in the list and trigger recomposition
                        phases = phases.map {
                            if (it.name == updatedPhase.name) updatedPhase else it
                        }.toMutableList()
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Add new phase button
        Button(
            onClick = {
                phases = (phases + GamePhase(
                    name = "Phase ${phases.size + 1}"
                )).toMutableList()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Phase")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Save button
        Button(
            onClick = {
                onSave(
                    GameRuleset(
                        id = ruleset.id,
                        name = rulesetName,
                        phases = phases
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Ruleset")
        }
    }
}