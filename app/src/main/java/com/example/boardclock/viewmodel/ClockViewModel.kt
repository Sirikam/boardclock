package com.example.boardclock.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.boardclock.model.GameSetup
import com.example.boardclock.model.PlayerClock
import com.example.boardclock.timer.MultiPlayerClock

class ClockViewModel : ViewModel() {

    private lateinit var clock: MultiPlayerClock

    private val _players = MutableLiveData<List<PlayerClock>>()
    val players: LiveData<List<PlayerClock>> = _players

    private val _currentPlayer = MutableLiveData<PlayerClock>()
    val currentPlayer: LiveData<PlayerClock> = _currentPlayer

    private val _timeExpired = MutableLiveData<PlayerClock>()
    val timeExpired: LiveData<PlayerClock> = _timeExpired

    fun initialize(setup: GameSetup) {

        val players = (1..setup.numPlayers).map {
            PlayerClock("Player $it", setup.initialTimeMillis)
        }

        clock = MultiPlayerClock(
            players = players.toMutableList(),
            incrementMillis = setup.incrementMillis
        )

        _players.value = players
        _currentPlayer.value = clock.getCurrentPlayer()

        clock.onTick = {
            _players.postValue(clock.getPlayers())
            _currentPlayer.postValue(clock.getCurrentPlayer())
        }

        clock.onTimeExpired = { player ->
            _timeExpired.postValue(player)
        }
    }

    fun startClock() {
        clock.start()
    }

    fun switchTurn() {
        clock.switchTurn()
        _currentPlayer.value = clock.getCurrentPlayer()
    }

    override fun onCleared() {
        super.onCleared()
        clock.stop()
    }
}