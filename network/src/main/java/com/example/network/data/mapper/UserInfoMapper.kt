package com.example.network.data.dto.mapper.network.repositoryImpl

import com.example.network.domain.model.repository.ProfileModel
import com.example.network.model.repository.UserModel

internal fun UserDto.toDomain(): UserModel = UserModel(
    id = id?: "",
    fullName = fullName,
    userName = userName,
    mail = mail,
    phone = phone
)

internal fun UserDto.toProfileModel(): ProfileModel = ProfileModel(
    id = id?: "",
    userName = userName,
    status = status,
    earned = earned,
    staked = staked,
    rank = rank
)

internal fun UserModel.toData(): UserDto = UserDto(
    id = id.ifEmpty { null },
    fullName = fullName,
    userName = userName,
    mail = mail,
    phone = phone
)