package com.example.network.data.repositoryImpl

import com.example.network.data.dto.mapper.network.repositoryImpl.SupaBase
import com.example.network.domain.model.repository.AuthRepository
import com.example.network.model.repository.UserModel
import io.github.jan.supabase.auth.auth
import android.util.Log
import com.example.network.data.dto.mapper.network.repositoryImpl.UserDto
import com.example.network.data.dto.mapper.network.repositoryImpl.toData
import com.example.network.domain.repository.ProfileRepository
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.from

class ProfileRepositoryImpl : ProfileRepository {
    private val supabase = SupaBase.supabase

    override suspend fun EditProfile(newName: String) {
        try {

            supabase.auth.awaitInitialization()
            val userId = supabase.auth.currentUserOrNull()?.id
                ?: throw IllegalStateException("Пользователь не авторизован")

            supabase.from("Users").update(
                { set("username", newName) }
            ) {
                filter { eq("id", userId) }
            }

            Log.d(
                "ProfileRepository",
                "[ProfileRepository]: Изменение - Имя пользователя успешно изменено на $newName"
            )

        } catch (e: Exception) {
            Log.e("ProfileRepository", "[ProfileRepository]: Ошибка изменения - ${e.message}")
            throw Exception(e.message ?: "Ошибка изменения")
        }
    }
}