package com.example.balldontliesoccer.models.responess

import com.example.balldontliesoccer.models.Player

data class PlayerResponse (
    val data: List<Player>,
    val meta: Meta?
)
data class Meta(
    val next_cursor: Int?,
    val per_page: Int?
)