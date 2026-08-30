package com.example.ktor_try1.core.presentation.util

import com.example.ktor_try1.core.domain.DataError


fun DataError.toUiText(): UiText {
    return when (this) {
        DataError.Network.BAD_REQUEST -> UiText.DynamicString("Invalid request. Please check your inputs.")
        DataError.Network.REQUEST_TIMEOUT -> UiText.DynamicString("Request timed out. Please try again.")
        DataError.Network.UNAUTHORIZED -> UiText.DynamicString("Unauthorized access. Please check your credentials.")
        DataError.Network.NO_INTERNET -> UiText.DynamicString("No internet connection. Check your network.")
        DataError.Network.SERVER_ERROR -> UiText.DynamicString("Server error occurred. Please try again later.")
        DataError.Network.SERIALIZATION_ERROR -> UiText.DynamicString("An error occurred while processing data.")
        DataError.Network.CONFLICT -> UiText.DynamicString("Conflict detected with current state.")
        DataError.Network.TOO_MANY_REQUESTS -> UiText.DynamicString("Too many requests. Please wait a moment.")
        DataError.Network.PAYLOAD_TOO_LARGE -> UiText.DynamicString("Request payload is too large.")
        DataError.Network.UNKNOWN -> UiText.DynamicString("An unknown network error occurred.")

        DataError.Local.DISK_FULL -> UiText.DynamicString("Device storage is full.")
        DataError.Local.NOT_FOUND -> UiText.DynamicString("Requested data not found.")
        DataError.Local.UNKNOWN -> UiText.DynamicString("An unknown local error occurred.")
    }
}