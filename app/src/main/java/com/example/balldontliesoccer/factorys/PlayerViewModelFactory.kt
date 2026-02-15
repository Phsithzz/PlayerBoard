package com.example.balldontliesoccer.factorys

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.balldontliesoccer.repositorys.PlayerRepository
import com.example.balldontliesoccer.viewmodels.PlayerViewModel

class PlayerViewModelFactory(
    val repository: PlayerRepository

): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PlayerViewModel::class.java)){
            return PlayerViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel Class")
    }
}