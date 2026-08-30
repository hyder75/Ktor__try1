package com.example.ktor_try1.core.data.network

import com.example.ktor_try1.core.domain.DataError
import com.example.ktor_try1.core.domain.NetworkResult
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.serialization.SerializationException
import java.net.ConnectException
import java.net.UnknownHostException
import kotlin.coroutines.cancellation.CancellationException

suspend inline fun <reified T> safeCall(
    execute: suspend () -> HttpResponse
): NetworkResult<T, DataError.Network> {
    val response = try {
        execute()
    } catch (_: UnresolvedAddressException) {
        return NetworkResult.Error(DataError.Network.NO_INTERNET)
    } catch (_: UnknownHostException) {
        return NetworkResult.Error(DataError.Network.NO_INTERNET)
    } catch (_: ConnectException) {
        return NetworkResult.Error(DataError.Network.NO_INTERNET)
    } catch (_: HttpRequestTimeoutException) {
        return NetworkResult.Error(DataError.Network.REQUEST_TIMEOUT)
    } catch (e: Exception) {
        if (e is CancellationException) throw e
        return NetworkResult.Error(DataError.Network.UNKNOWN)
    }

    return responseToResult(response)
}

suspend inline fun <reified T> responseToResult(
    response: HttpResponse
): NetworkResult<T, DataError.Network> {
    return when (response.status.value) {
        in 200..299 -> {
            try {
                NetworkResult.Success(response.body<T>())
            } catch (e: Exception) { // 👈 غيرها إلى Exception
                e.printStackTrace() // 👈 هذا السطر السحري سيطبع لنا المشكلة في الـ Logcat
                NetworkResult.Error(DataError.Network.SERIALIZATION_ERROR)
            }
        }
        400 -> NetworkResult.Error(DataError.Network.BAD_REQUEST)
        401 -> NetworkResult.Error(DataError.Network.UNAUTHORIZED)
        408 -> NetworkResult.Error(DataError.Network.REQUEST_TIMEOUT)
        409 -> NetworkResult.Error(DataError.Network.CONFLICT)
        413 -> NetworkResult.Error(DataError.Network.PAYLOAD_TOO_LARGE)
        429 -> NetworkResult.Error(DataError.Network.TOO_MANY_REQUESTS)
        in 500..599 -> NetworkResult.Error(DataError.Network.SERVER_ERROR)
        else -> NetworkResult.Error(DataError.Network.UNKNOWN)
    }
}