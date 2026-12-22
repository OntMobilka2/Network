package com.example.network.data.dto.mapper.network.repositoryImpl

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class UserDto(

    @SerialName("id")
    val id: String? = null,

    @SerialName("full_name")
    val fullName: String = "",

    @SerialName("user_name")
    val userName: String = "",

    @SerialName("mail")
    val mail: String = "",

    @SerialName("phone")
    val phone: String = "",

    @SerialName("status")
    val status: String = "online",

    @SerialName("earned")
    val earned: Int = 0,

    @SerialName("staked")
    val staked: Int = 0,

    @SerialName("rank")
    val rank: String = "Bronze Player"
)
