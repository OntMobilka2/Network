package com.example.network.model.repository

data class UserModel(
    val id: String = "",
    val fullName: String,
    val userName: String,
    val mail: String,
    val phone: String
)