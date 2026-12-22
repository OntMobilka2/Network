package com.example.network.data.dto.mapper.network.repositoryImpl

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

internal object SupaBase {
    val supabase: SupabaseClient = createSupabaseClient(
        supabaseUrl = "https://onnenrbmrbdihewtnnms.supabase.co",
        supabaseKey = "sb_publishable_sewAONu7jGBPavrSEJk3WA_URWLE9ci"
    ){
        install(Auth)
        install(Postgrest)
    }
}