package com.example.ktor_try1.core.domain

typealias RootError = Error
sealed interface NetworkResult<out D, out E : RootError> {
    data class Success<D>(val data: D) : NetworkResult<D, Nothing>
    data class Error<E : RootError>(val error: E) : NetworkResult<Nothing, E>
}

