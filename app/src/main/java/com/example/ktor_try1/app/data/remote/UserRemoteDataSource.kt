package com.example.ktor_try1.app.data.remote

import com.example.ktor_try1.app.data.remote.dto.UserDto
import com.example.ktor_try1.app.domain.model.User
import com.example.ktor_try1.core.domain.DataError
import com.example.ktor_try1.core.domain.NetworkResult


interface UserRemoteDataSource {
    suspend fun fetchUsers(): NetworkResult<List<UserDto>, DataError.Network>
}