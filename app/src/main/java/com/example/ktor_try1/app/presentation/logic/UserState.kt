package com.example.ktor_try1.app.presentation.logic

import com.example.ktor_try1.app.domain.model.User

data class UserState(
    val user: List<User> = emptyList(),
    val loading: Boolean = false
)
