package com.example.findemy.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("user_prefs")

class UserPreferences(private val context: Context) {
    companion object {
        val KEY_TOKEN = stringPreferencesKey("token")
        val KEY_NAME = stringPreferencesKey("name")
        val KEY_EMAIL = stringPreferencesKey("email")
        val KEY_ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
    }

    val token: Flow<String?> = context.dataStore.data.map { it[KEY_TOKEN] }
    val name: Flow<String?> = context.dataStore.data.map { it[KEY_NAME] }
    val email: Flow<String?> = context.dataStore.data.map { it[KEY_EMAIL] }
    val onboardingDone: Flow<Boolean> = context.dataStore.data.map { it[KEY_ONBOARDING_DONE] ?: false }

    suspend fun saveUserData(token: String, name: String, email: String) {
        context.dataStore.edit { prefs ->
            prefs[KEY_TOKEN] = token
            prefs[KEY_NAME] = name
            prefs[KEY_EMAIL] = email
        }
    }

    suspend fun setOnboardingDone() {
        context.dataStore.edit { prefs ->
            prefs[KEY_ONBOARDING_DONE] = true
        }
    }

    suspend fun isOnboardingDone(): Boolean {
        return onboardingDone.first()
    }

    suspend fun getToken(): String? {
        return token.first()
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}
