package com.example.balldontliesoccer.repositorys

import com.example.balldontliesoccer.models.Player
import com.example.balldontliesoccer.services.ApiService

class PlayerRepository(
    private val api: ApiService
) {
    suspend fun getAllPlayer(): List<Player>{
        return api.getAllPlayer("apikey").data //เอาไว้ใส่API KEY ของตนเองถ้าใช้จริง
    }
}