package com.example.boardclock.ui.setup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import com.example.boardclock.model.GameRuleset
import com.example.boardclock.model.GameSetup
import com.example.boardclock.rulesets.DefaultRulesets
import com.example.boardclock.rulesets.RulesetRepository

@Composable
fun SetupScreen(
    onStartGame: (GameSetup) -> Unit,
    navController: NavController
) {

    var numPlayers by rememberSaveable { mutableStateOf(2) }
    var minutes by rememberSaveable { mutableStateOf(5) }
    var seconds by rememberSaveable { mutableStateOf(0) }
    var incrementSeconds by rememberSaveable { mutableStateOf(0) }

    var rulesets by remember { mutableStateOf<List<GameRuleset>>(emptyList()) }
    var selectedRuleset by remember { mutableStateOf<GameRuleset?>(null) }
    var expanded by remember { mutableStateOf(false) }

    val context = LocalContext.current

    // Runs once when the screen appears
    LaunchedEffect(Unit) {
        val repo = RulesetRepository(context)
        rulesets = repo.getAllRulesets()
        selectedRuleset = rulesets.firstOrNull()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        SetupRow(
            label = "Players",
            value = numPlayers.toString(),
            onMinus = { if (numPlayers > 2) numPlayers-- },
            onPlus = { if (numPlayers < 8) numPlayers++ }
        )

        SetupRow(
            label = "Time",
            value = "%02d:%02d".format(minutes, seconds),
            onMinus = {
                if (minutes>0) minutes--

            },
            onPlus = {
                minutes++
            }
        )

        SetupRow(
            label = "Increment",
            value = "$incrementSeconds s",
            onMinus = { if (incrementSeconds > 0) incrementSeconds-- },
            onPlus = { incrementSeconds++ }
        )

        // --- Ruleset selector ---
        RulesetSelector(
            rulesets = rulesets,
            selectedRuleset = selectedRuleset,
            navController = navController,
            onSelect = { selectedRuleset = it }
        )

        Spacer(Modifier.height(1.dp))

        Button(
            onClick = {

                val totalMillis = (minutes * 60 + seconds) * 1000L

                val ruleset = selectedRuleset
                    ?: DefaultRulesets.Standard

                onStartGame(
                    GameSetup(
                        numPlayers = numPlayers,
                        initialTimeMillis = totalMillis,
                        incrementMillis = incrementSeconds * 1000L,
                        ruleset = ruleset
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Start Game")
        }
    }
}

@Composable
fun SetupRow(
    label: String,
    value: String,
    onMinus: () -> Unit,
    onPlus: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        // Label on top
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge
        )

        // Row with value + buttons
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            // Minus button
            SmallButton("-", onMinus)

            // Value centered
            Text(
                text = value,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium
            )

            // Plus button
            SmallButton("+", onPlus)
        }
    }
}

@Composable
fun SmallButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
        modifier = Modifier.height(40.dp)
    ) {
        Text(text)
    }
}