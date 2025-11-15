package com.example.findemy.data.repository

import android.content.Context
import com.example.findemy.data.local.UserPreferences
import com.example.findemy.data.model.JadwalRequest
import com.example.findemy.data.model.Jadwal
import com.example.findemy.data.model.JadwalListResponse
import com.example.findemy.data.model.JadwalSingleResponse
import com.example.findemy.data.model.MessageResponse
import com.example.findemy.data.remote.ApiClient
import com.example.findemy.data.remote.jadwal.JadwalService
import kotlinx.coroutines.flow.first
import org.json.JSONObject
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

class JadwalRepository(private val context: Context) {
    private val api = ApiClient.retrofit.create(JadwalService::class.java)
    private val userPreferences = UserPreferences(context)

    /** ===========================
     *  GET Jadwals
     *  =========================== */
    suspend fun getJadwals(hari: String? = null): Result<JadwalListResponse> {
        return try {
            val token = userPreferences.token.first()
            if (token.isNullOrEmpty()) {
                return Result.failure(Exception("Token tidak ditemukan. Silakan login kembali."))
            }

            ApiClient.setToken(token)
            val response = api.getJadwals(hari)

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Data tidak ditemukan"))
                }
            } else {
                val errorMessage = parseErrorMessage(response)
                Result.failure(Exception(errorMessage))
            }
        } catch (e: HttpException) {
            val errorMessage = parseHttpException(e)
            Result.failure(Exception(errorMessage))
        } catch (e: IOException) {
            Result.failure(Exception("Tidak dapat terhubung ke server"))
        } catch (e: Exception) {
            Result.failure(Exception(e.message ?: "Terjadi kesalahan"))
        }
    }

    /** ===========================
     *  CREATE Jadwal
     *  =========================== */
    suspend fun createJadwal(request: JadwalRequest): Result<Jadwal> {
        return try {
            val token = userPreferences.token.first()
            if (token.isNullOrEmpty()) {
                return Result.failure(Exception("Token tidak ditemukan. Silakan login kembali."))
            }

            ApiClient.setToken(token)
            val response = api.createJadwal(request)

            if (response.isSuccessful) {
                val body = response.body()
                if (body?.data != null) {
                    Result.success(body.data)
                } else {
                    Result.failure(Exception("Gagal membuat jadwal"))
                }
            } else {
                val errorMessage = parseErrorMessage(response)
                Result.failure(Exception(errorMessage))
            }
        } catch (e: HttpException) {
            val errorMessage = parseHttpException(e)
            Result.failure(Exception(errorMessage))
        } catch (e: IOException) {
            Result.failure(Exception("Tidak dapat terhubung ke server"))
        } catch (e: Exception) {
            Result.failure(Exception(e.message ?: "Terjadi kesalahan"))
        }
    }

    /** ===========================
     *  UPDATE Jadwal
     *  =========================== */
    suspend fun updateJadwal(id: Int, request: JadwalRequest): Result<Jadwal> {
        return try {
            val token = userPreferences.token.first()
            if (token.isNullOrEmpty()) {
                return Result.failure(Exception("Token tidak ditemukan. Silakan login kembali."))
            }

            ApiClient.setToken(token)
            val response = api.updateJadwal(id, request)

            if (response.isSuccessful) {
                val body = response.body()
                if (body?.data != null) {
                    Result.success(body.data)
                } else {
                    Result.failure(Exception("Gagal mengupdate jadwal"))
                }
            } else {
                val errorMessage = parseErrorMessage(response)
                Result.failure(Exception(errorMessage))
            }
        } catch (e: HttpException) {
            val errorMessage = parseHttpException(e)
            Result.failure(Exception(errorMessage))
        } catch (e: IOException) {
            Result.failure(Exception("Tidak dapat terhubung ke server"))
        } catch (e: Exception) {
            Result.failure(Exception(e.message ?: "Terjadi kesalahan"))
        }
    }

    /** ===========================
     *  DELETE Jadwal
     *  =========================== */
    suspend fun deleteJadwal(id: Int): Result<String> {
        return try {
            val token = userPreferences.token.first()
            if (token.isNullOrEmpty()) {
                return Result.failure(Exception("Token tidak ditemukan. Silakan login kembali."))
            }

            ApiClient.setToken(token)
            val response = api.deleteJadwal(id)

            if (response.isSuccessful) {
                val body = response.body()
                Result.success(body?.message ?: "Jadwal berhasil dihapus")
            } else {
                val errorMessage = parseErrorMessage(response)
                Result.failure(Exception(errorMessage))
            }
        } catch (e: HttpException) {
            val errorMessage = parseHttpException(e)
            Result.failure(Exception(errorMessage))
        } catch (e: IOException) {
            Result.failure(Exception("Tidak dapat terhubung ke server"))
        } catch (e: Exception) {
            Result.failure(Exception(e.message ?: "Terjadi kesalahan"))
        }
    }

    /** ===========================
     *  Helper: Parse Error Message dari Response
     *  =========================== */
    private fun parseErrorMessage(response: Response<*>): String {
        return try {
            val errorBody = response.errorBody()?.string()
            if (errorBody != null) {
                val json = JSONObject(errorBody)
                json.optString("message", "Terjadi kesalahan pada server")
            } else {
                "Terjadi kesalahan pada server"
            }
        } catch (e: Exception) {
            "Terjadi kesalahan pada server"
        }
    }

    /** ===========================
     *  Helper: Parse Error dari HttpException
     *  =========================== */
    private fun parseHttpException(e: HttpException): String {
        return try {
            val errorBody = e.response()?.errorBody()?.string()
            if (errorBody != null) {
                val json = JSONObject(errorBody)
                json.optString("message", "Terjadi kesalahan pada server")
            } else {
                "Terjadi kesalahan pada server"
            }
        } catch (ex: Exception) {
            "Terjadi kesalahan pada server"
        }
    }
}