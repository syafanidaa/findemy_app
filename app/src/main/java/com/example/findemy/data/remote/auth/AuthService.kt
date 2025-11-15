package com.example.findemy.data.remote.auth

import com.example.findemy.data.model.LoginRequest
import com.example.findemy.data.model.AuthResponse
import com.example.findemy.data.model.ForgotPasswordRequest
import com.example.findemy.data.model.ForgotPasswordResponse
import com.example.findemy.data.model.RegisterRequest
import com.example.findemy.data.model.ResetPasswordRequest
import com.example.findemy.data.model.VerifyCodeRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("forgot-password")
    suspend fun forgotPassword(@Body request: ForgotPasswordRequest): Response<ForgotPasswordResponse>

    @POST("verify-code")
    suspend fun verifyCode(@Body request: VerifyCodeRequest): Response<ForgotPasswordResponse>

    @POST("reset-password")
    suspend fun resetPassword(@Body request: ResetPasswordRequest): Response<ForgotPasswordResponse>
}
