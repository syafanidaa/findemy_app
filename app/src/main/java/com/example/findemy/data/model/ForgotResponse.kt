package com.example.findemy.data.model

data class ForgotPasswordResponse(
    val meta: MetaResponse
)

data class MetaResponse(
    val status_code: Int,
    val status: String,
    val message: String
)