package com.example.boardclock.ui.game

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.boardclock.model.PlayerClock
import com.example.boardclock.util.formatTime
import com.example.boardclock.viewmodel.ClockViewModel

@Composable
fun BoardclockApp(clockViewModel: ClockViewModel, navController: NavController) {
    val players by clockViewModel.players.observeAsState(emptyList())
    val currentPlayer by clockViewModel.currentPlayer.observeAsState()

    Row(modifier = Modifier.fillMaxSize()) {

        PlayerList(
            players = players,
            currentPlayer = currentPlayer,
            modifier = Modifier.weight(0.3f)
        )

        ActivePlayerView(
            player = currentPlayer,
            modifier = Modifier.weight(0.7f),
            onTap = { clockViewModel.switchTurn() }
        )
    }
}


@Composable
fun PlayerClockView(
    player: PlayerClock,
    isCurrent: Boolean,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor =
                if (isCurrent) MaterialTheme.colorScheme.primaryContainer
                else MaterialTheme.colorScheme.surface
        )
    ) {

        Column(
            modifier = Modifier.Companion.padding(20.dp)
        ) {

            Text(
                text = player.name,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = formatTime(player.remainingTimeMillis),
                style = MaterialTheme.typography.displaySmall
            )

        }
    }
}

@Composable
fun PlayerList(
    players: List<PlayerClock>,
    currentPlayer: PlayerClock?,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxHeight()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        players.forEach { player ->

            val isCurrent = player == currentPlayer

            Text(
                text = "${player.name}  ${formatTime(player.remainingTimeMillis)}",
                style =
                    if (isCurrent)
                        MaterialTheme.typography.titleMedium
                    else
                        MaterialTheme.typography.bodyMedium,
                fontWeight =
                    if (isCurrent) FontWeight.Bold
                    else FontWeight.Normal
            )
        }
    }
}

@Composable
fun ActivePlayerView(
    player: PlayerClock?,
    onTap: () -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxHeight()
            .clickable { onTap() }   // ← tap anywhere
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {

        if (player != null) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = player.name,
                    style = MaterialTheme.typography.headlineMedium
                )

                Text(
                    text = formatTime(player.remainingTimeMillis),
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}