package com.example.boardclock.model

data class GameSetup(
    val numPlayers: Int = 2,
    val initialTimeMillis: Long = 300_000L, // 5 minutes
    val incrementMillis: Long = 0L,          // extra time per turn
    val ruleset: GameRuleset
)