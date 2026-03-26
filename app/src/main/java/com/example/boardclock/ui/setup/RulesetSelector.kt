package com.example.boardclock.ui.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.boardclock.model.GameRuleset

@Composable
fun RulesetSelector(
    rulesets: List<GameRuleset>,
    selectedRuleset: GameRuleset?,
    navController: NavController,
    onSelect: (GameRuleset) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    // Label on top
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Ruleset:", style = MaterialTheme.typography.labelLarge)

        Box(modifier = Modifier.fillMaxWidth()) {
            // Main dropdown button
            Button(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Display selected ruleset name
                    Text(selectedRuleset?.name ?: "Select")

                    // Gear button inside the dropdown row
                    IconButton(
                        onClick = {
                            selectedRuleset?.let {
                                navController.navigate("advanced_ruleset/${it.id}")
                            }
                        },
                        modifier = Modifier.size(28.dp) // smaller gear
                    ) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Advanced Settings"
                        )
                    }
                }
            }

            // Dropdown menu
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth()
            ) {
                rulesets.forEach { ruleset ->
                    DropdownMenuItem(
                        text = { Text(ruleset.name) },
                        onClick = {
                            onSelect(ruleset)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}
