package com.example.boardclock.rulesets

import com.example.boardclock.model.GamePhase
import com.example.boardclock.model.GameRuleset
import com.example.boardclock.model.PhaseType
import com.example.boardclock.model.TurnOrder

object DefaultRulesets {

    val Standard = GameRuleset(
        id = "standard",
        name = "Standard",
        phases = listOf(
            GamePhase(
                name = "Turn",
                type = PhaseType.TIMER,
                turnOrder = TurnOrder.ASCENDING
            )
        )
    )

    val PowerGrid = GameRuleset(
        id = "powergrid",
        name = "Power Grid",
        phases = listOf(
            GamePhase("Designate Turn Order", PhaseType.ADMIN, TurnOrder.MANUAL),
            GamePhase("Auction", PhaseType.PAUSED, TurnOrder.ASCENDING),
            GamePhase("Buy Resources", PhaseType.TIMER, TurnOrder.DESCENDING),
            GamePhase("Build Houses", PhaseType.TIMER, TurnOrder.DESCENDING)
        )
    )

    val all = listOf(
        Standard,
        PowerGrid
    )

}