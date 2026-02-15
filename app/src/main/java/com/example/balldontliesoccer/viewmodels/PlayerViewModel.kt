package com.example.balldontliesoccer.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.balldontliesoccer.repositorys.PlayerRepository
import com.example.balldontliesoccer.states.PlayerState
import kotlinx.coroutines.launch

class PlayerViewModel(
    private val repository: PlayerRepository
): ViewModel() {

    private val _state = MutableLiveData<PlayerState>()
    val state: LiveData<PlayerState> = _state

    init {
        loadPlayer()
    }

    private fun loadPlayer(){
        _state.value = PlayerState.Loading

        viewModelScope.launch {
            try {
                val players = repository.getAllPlayer()
                _state.value = PlayerState.Success(players)
            }
            catch (e: Exception){
                _state.value = PlayerState.Error(e.message?: "Error")
            }
        }
    }


}