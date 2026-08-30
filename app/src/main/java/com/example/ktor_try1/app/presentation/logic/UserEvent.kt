package com.example.ktor_try1.app.presentation.logic

import com.example.ktor_try1.core.presentation.util.UiText

sealed interface UserEvent {
    data class ShowError(val error: UiText) : UserEvent
}