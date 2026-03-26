package com.example.boardclock.model

data class GameRuleset(
    val id: String,
    val name: String,
    val phases: List<GamePhase>
)