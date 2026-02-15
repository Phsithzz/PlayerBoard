package com.example.balldontliesoccer.models


data class Player(
    val id: Int,
    val first_name: String?,
    val last_name: String?,
    val display_name: String?,
    val short_name: String?,
    val date_of_birth: String?,
    val age: Int?,
    val height: String?,
    val weight: String?,
    val citizenship: String?,
    val team_ids: List<Int>?
)
