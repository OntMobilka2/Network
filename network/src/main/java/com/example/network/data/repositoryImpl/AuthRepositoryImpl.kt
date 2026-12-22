package com.example.network.data.repositoryImpl

import com.example.network.data.dto.mapper.network.repositoryImpl.SupaBase
import com.example.network.domain.model.repository.AuthRepository
import com.example.network.model.repository.UserModel
import io.github.jan.supabase.auth.auth
import android.util.Log
import com.example.network.data.dto.mapper.network.repositoryImpl.toData
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.from

class AuthRepositoryImpl : AuthRepository{
    private val supabase = SupaBase.supabase

    override suspend fun SignUp(userModel: UserModel, password: String) {
        try{
            val result = supabase.auth.signUpWith(Email){
                email = userModel.mail
                this.password = password
            }

            val currentId = result?.id ?: SupaBase.supabase.auth.currentUserOrNull()?.id?:""

            val userDto = userModel.copy(id = currentId).toData()

            supabase.from("Users_Info").insert(userDto)

            Log.d("AuthRepository", "[AuthRepository]: Регистрация - Создан пользователь ${userModel.userName}")


        }catch(e:Exception){
            Log.e("AuthRepository", "[AuthRepository]: Ошибка регистарции - ${e.message}")
            throw Exception(e.message ?: "Ошибка регистрации")
        }
    }

    override suspend fun SignIn(mail: String, password: String){
        try{
            supabase.auth.signInWith(Email){
                email = mail
                this.password = password
            }

            Log.d("AuthRepository", "[AuthRepository]: Вход - Успешная авторизация")
        }catch (e: Exception){
            Log.e("AuthRepository", "[AuthRepository]: Ошибка входа - ${e.message}")
            throw Exception(e.message?:"Неверная почта или пароль")
        }
    }

    override suspend fun LogOut(){
        try {
            supabase.auth.signOut()
            Log.i("AuthRepository", "[AuthRepository]: Выход")
        } catch (e: Exception) {
            Log.e("AuthRepository", "[AuthRepository]: Ошибка выхода — ${e.message}")
            throw Exception(e.message ?: "Ошибка выхода из аккаунта")
        }
    }
}