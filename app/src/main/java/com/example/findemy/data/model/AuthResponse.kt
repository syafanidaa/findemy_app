package com.example.findemy.data.model

data class AuthResponse(
    val message: String?,
    val token: String?,
    val user: UserData?
)

data class UserData(
    val id: Int,
    val name: String,
    val email: String
)
