package com.example.boardclock.rulesets

import android.content.Context
import com.example.boardclock.model.GameRuleset
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object RulesetStorage {

    private const val FILE_NAME = "rulesets.json"

    fun save(context: Context, ruleset: GameRuleset) {

        val rulesets = load(context).toMutableList()
        rulesets.add(ruleset)

        val json = Gson().toJson(rulesets)

        context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE).use {
            it.write(json.toByteArray())
        }
    }

    fun load(context: Context): List<GameRuleset> {

        return try {

            val json = context.openFileInput(FILE_NAME)
                .bufferedReader()
                .readText()

            val type = object : TypeToken<List<GameRuleset>>() {}.type

            Gson().fromJson(json, type)

        } catch (e: Exception) {
            emptyList()
        }
    }
}