package com.example.balldontliesoccer.services

import com.example.balldontliesoccer.models.responess.PlayerResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header

interface ApiService {

    @GET("players")
    suspend fun getAllPlayer(
        @Header("Authorization") apiKey:String
    ): PlayerResponse
}

object RetrofitInstance{
    private const val BASE_URL ="https://api.balldontlie.io/laliga/v1/"
    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}