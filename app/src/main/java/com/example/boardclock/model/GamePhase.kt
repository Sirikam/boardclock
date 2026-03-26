package com.example.boardclock.model

data class GamePhase(
    val name: String,
    val type: PhaseType = PhaseType.TIMER,
    val turnOrder: TurnOrder = TurnOrder.ASCENDING,
    val turnsPerPhase: Int = 1
)