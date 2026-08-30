package com.example.ktor_try1.app.domain.use_case

import com.example.ktor_try1.app.domain.model.User
import com.example.ktor_try1.app.domain.repository.UserRepository
import com.example.ktor_try1.core.domain.DataError
import com.example.ktor_try1.core.domain.NetworkResult

class GetUsersUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(): NetworkResult<List<User>, DataError.Network>{
            return repository.fetchUsers()
    }
}