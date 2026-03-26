package com.example.boardclock.rulesets

import android.content.Context
import com.example.boardclock.model.GameRuleset

class RulesetRepository(private val context: Context) {

    fun getAllRulesets(): List<GameRuleset> {
        return DefaultRulesets.all + loadCustomRulesets()
    }

    fun saveCustomRuleset(ruleset: GameRuleset) {
        RulesetStorage.save(context, ruleset)
    }

    private fun loadCustomRulesets(): List<GameRuleset> {
        return RulesetStorage.load(context)
    }

}