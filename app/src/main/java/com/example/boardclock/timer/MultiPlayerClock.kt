package com.example.boardclock.timer

import android.os.CountDownTimer
import com.example.boardclock.model.PlayerClock

class MultiPlayerClock(
    private val players: MutableList<PlayerClock>,
    private val tickInterval: Long = 1000L,
    var incrementMillis: Long = 0L
) {

    private var currentPlayerIndex = 0
    private var timer: CountDownTimer? = null

    var onTick: ((PlayerClock) -> Unit)? = null
    var onTimeExpired: ((PlayerClock) -> Unit)? = null

    fun start() {
        startTimerForCurrentPlayer()
    }

    fun switchTurn() {
        // 1️⃣ Stop current timer
        timer?.cancel()

        // 2️⃣ Apply increment to the player who just finished their turn
        val previousPlayer = players[currentPlayerIndex]
        val updatedPlayer = previousPlayer.copy(
            remainingTimeMillis = previousPlayer.remainingTimeMillis + incrementMillis
        )
        players[currentPlayerIndex] = updatedPlayer

        // Notify observers/UI that this player’s time changed
        onTick?.invoke(updatedPlayer)

        // 3️⃣ Move to the next player
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size

        // 4️⃣ Start timer for the next player
        startTimerForCurrentPlayer()
    }

    fun getCurrentPlayer(): PlayerClock {
        return players[currentPlayerIndex]
    }

    private fun startTimerForCurrentPlayer() {

        val player = players[currentPlayerIndex]

        timer = object : CountDownTimer(player.remainingTimeMillis, tickInterval) {

            override fun onTick(millisUntilFinished: Long) {
                val updatedPlayer = player.copy(
                    remainingTimeMillis = millisUntilFinished
                )
                players[currentPlayerIndex] = updatedPlayer

                onTick?.invoke(updatedPlayer)
            }

            override fun onFinish() {
                val updatedPlayer = player.copy(
                    remainingTimeMillis = 0
                )
                players[currentPlayerIndex] = updatedPlayer
                onTimeExpired?.invoke(updatedPlayer)
            }

        }.start()
    }

    fun getPlayers(): List<PlayerClock> {
        return players.toList()
    }

    fun stop() {
        timer?.cancel()
    }
}