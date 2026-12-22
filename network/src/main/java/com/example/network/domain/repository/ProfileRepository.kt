package com.example.network.domain.repository

interface ProfileRepository {
    suspend fun EditProfile(newName: String)

//    suspend fun GetInfoProfile() : ProfileRepository
}