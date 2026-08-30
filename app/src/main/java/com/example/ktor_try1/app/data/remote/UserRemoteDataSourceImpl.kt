package com.example.ktor_try1.app.data.remote

import com.example.ktor_try1.app.data.remote.dto.UserDto
import com.example.ktor_try1.core.data.network.safeCall
import com.example.ktor_try1.core.domain.DataError
import com.example.ktor_try1.core.domain.NetworkResult
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class UserRemoteDataSourceImpl(
   private val client: HttpClient
) : UserRemoteDataSource{
    override suspend fun fetchUsers(): NetworkResult <List<UserDto>, DataError.Network> {
       return safeCall {
           client.get("https://jsonplaceholder.typicode.com/users")
       }
    }

}