package com.example.ktor_try1.app.data.repository

import com.example.ktor_try1.app.data.mapper.toUser
import com.example.ktor_try1.app.data.remote.UserRemoteDataSource
import com.example.ktor_try1.app.domain.model.User
import com.example.ktor_try1.app.domain.repository.UserRepository
import com.example.ktor_try1.core.domain.DataError
import com.example.ktor_try1.core.domain.NetworkResult

class UserRepositoryImpl(
    private val userRemoteDataSource: UserRemoteDataSource
) : UserRepository {

    override suspend fun fetchUsers(): NetworkResult<List<User>, DataError.Network> {
        val result = userRemoteDataSource.fetchUsers()
        return when (result) {
            is NetworkResult.Error -> {
                NetworkResult.Error(result.error)
            }

            is NetworkResult.Success -> {
                val cleanUser = result.data.map { it.toUser() }
                NetworkResult.Success(cleanUser)
            }
        }
    }
}