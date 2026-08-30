package com.example.ktor_try1.app.domain.repository

import com.example.ktor_try1.app.domain.model.User
import com.example.ktor_try1.core.domain.DataError
import com.example.ktor_try1.core.domain.NetworkResult

interface UserRepository {
    suspend fun fetchUsers() : NetworkResult<List<User>, DataError.Network>
}