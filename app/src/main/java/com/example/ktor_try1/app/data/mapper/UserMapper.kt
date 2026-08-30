package com.example.ktor_try1.app.data.mapper

import com.example.ktor_try1.app.data.remote.dto.UserDto
import com.example.ktor_try1.app.domain.model.User

fun UserDto.toUser(): User{
    return User(
        name = name,
        id = id
    )
}