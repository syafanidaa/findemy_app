package com.example.findemy.data.repository

import com.example.findemy.data.model.LoginRequest
import com.example.findemy.data.model.RegisterRequest
import com.example.findemy.data.model.AuthResponse
import com.example.findemy.data.model.ForgotPasswordRequest
import com.example.findemy.data.model.ForgotPasswordResponse
import com.example.findemy.data.model.ResetPasswordRequest
import com.example.findemy.data.model.VerifyCodeRequest
import com.example.findemy.data.remote.ApiClient
import com.example.findemy.data.remote.auth.AuthService
import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException

class AuthRepository {
    private val api = ApiClient.retrofit.create(AuthService::class.java)

    suspend fun login(email: String, password: String): Result<AuthResponse> {
        return try {
            val response = api.login(LoginRequest(email, password))
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Response kosong dari server"))
                }
            } else {

                val errorBody = response.errorBody()?.string()
                val errorMessage = try {
                    val json = JSONObject(errorBody ?: "{}")
                    json.optString("message", "Login gagal")
                } catch (e: Exception) {
                    "Login gagal"
                }
                Result.failure(Exception(errorMessage))
            }
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            val message = try {
                val json = JSONObject(errorBody ?: "{}")
                json.optString("message", "Login gagal")
            } catch (ex: Exception) {
                "Login gagal"
            }
            Result.failure(Exception(message))
        } catch (e: IOException) {
            Result.failure(Exception("Tidak dapat terhubung ke server"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(
        name: String,
        email: String,
        password: String,
    ): Result<AuthResponse> {
        return try {
            val response = api.register(RegisterRequest(name, email, password))
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Response kosong dari server"))
                }
            } else {
                val errorBody = response.errorBody()?.string()
                val errorMessage = try {
                    val json = JSONObject(errorBody ?: "{}")

                    if (json.has("errors")) {
                        val errors = json.getJSONObject("errors")
                        val firstError = errors.keys().asSequence().firstOrNull()
                        if (firstError != null) {
                            val errorArray = errors.getJSONArray(firstError)
                            errorArray.getString(0)
                        } else {
                            json.optString("message", "Registrasi gagal")
                        }
                    } else {
                        json.optString("message", "Registrasi gagal")
                    }
                } catch (e: Exception) {
                    "Registrasi gagal"
                }
                Result.failure(Exception(errorMessage))
            }
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            val message = try {
                val json = JSONObject(errorBody ?: "{}")
                if (json.has("errors")) {
                    val errors = json.getJSONObject("errors")
                    val firstError = errors.keys().asSequence().firstOrNull()
                    if (firstError != null) {
                        val errorArray = errors.getJSONArray(firstError)
                        errorArray.getString(0)
                    } else {
                        json.optString("message", "Registrasi gagal")
                    }
                } else {
                    json.optString("message", "Registrasi gagal")
                }
            } catch (ex: Exception) {
                "Registrasi gagal"
            }
            Result.failure(Exception(message))
        } catch (e: IOException) {
            Result.failure(Exception("Tidak dapat terhubung ke server"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun forgotPassword(email: String): Result<ForgotPasswordResponse> {
        return try {
            val response = api.forgotPassword(ForgotPasswordRequest(email))
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Response kosong dari server"))
                }
            } else {
                val errorBody = response.errorBody()?.string()
                val errorMessage = try {
                    val json = JSONObject(errorBody ?: "{}")
                    json.getJSONObject("meta").optString("message", "Gagal mengirim kode")
                } catch (e: Exception) {
                    "Gagal mengirim kode"
                }
                Result.failure(Exception(errorMessage))
            }
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            val message = try {
                val json = JSONObject(errorBody ?: "{}")
                json.getJSONObject("meta").optString("message", "Gagal mengirim kode")
            } catch (ex: Exception) {
                "Gagal mengirim kode"
            }
            Result.failure(Exception(message))
        } catch (e: IOException) {
            Result.failure(Exception("Tidak dapat terhubung ke server"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun verifyCode(email: String, code: String): Result<ForgotPasswordResponse> {
        return try {
            val response = api.verifyCode(VerifyCodeRequest(email, code))
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Response kosong dari server"))
                }
            } else {
                val errorBody = response.errorBody()?.string()
                val errorMessage = try {
                    val json = JSONObject(errorBody ?: "{}")
                    json.getJSONObject("meta").optString("message", "Kode tidak valid")
                } catch (e: Exception) {
                    "Kode tidak valid"
                }
                Result.failure(Exception(errorMessage))
            }
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            val message = try {
                val json = JSONObject(errorBody ?: "{}")
                json.getJSONObject("meta").optString("message", "Kode tidak valid")
            } catch (ex: Exception) {
                "Kode tidak valid"
            }
            Result.failure(Exception(message))
        } catch (e: IOException) {
            Result.failure(Exception("Tidak dapat terhubung ke server"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun resetPassword(email: String, code: String, password: String): Result<ForgotPasswordResponse> {
        return try {
            val response = api.resetPassword(ResetPasswordRequest(email, code, password))
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Response kosong dari server"))
                }
            } else {
                val errorBody = response.errorBody()?.string()
                val errorMessage = try {
                    val json = JSONObject(errorBody ?: "{}")
                    json.getJSONObject("meta").optString("message", "Gagal reset password")
                } catch (e: Exception) {
                    "Gagal reset password"
                }
                Result.failure(Exception(errorMessage))
            }
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            val message = try {
                val json = JSONObject(errorBody ?: "{}")
                json.getJSONObject("meta").optString("message", "Gagal reset password")
            } catch (ex: Exception) {
                "Gagal reset password"
            }
            Result.failure(Exception(message))
        } catch (e: IOException) {
            Result.failure(Exception("Tidak dapat terhubung ke server"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}