package com.example.balldontliesoccer.states

import com.example.balldontliesoccer.models.Player

sealed class PlayerState {

    object Loading: PlayerState()
    data class Success(val players:List<Player>) : PlayerState()
    data class Error(val message:String?) : PlayerState()
}