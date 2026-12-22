package com.example.network.domain.model.repository

import com.example.network.model.repository.UserModel

interface AuthRepository{
    suspend fun SignIn(mail: String, password: String)

    suspend fun SignUp(userModel: UserModel, password: String)

    suspend fun LogOut()
}