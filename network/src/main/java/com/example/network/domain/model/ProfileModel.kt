package com.example.network.domain.model.repository

data class ProfileModel(
    val id: String = "",
    val userName: String,
    val status: String,
    val earned: Int,
    val staked: Int,
    val rank: String
)