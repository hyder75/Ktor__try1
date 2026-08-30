package com.example.ktor_try1.app.data.remote.dto

// تأكد من وجود هذا الاستيراد تحديداً
import kotlinx.serialization.Serializable

@Serializable // 👈 هذا هو الختم السحري الذي يبحث عنه Ktor!
data class UserDto(
    val id: Int,
    val name: String
)