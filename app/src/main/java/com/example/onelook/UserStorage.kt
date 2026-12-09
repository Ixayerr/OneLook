package com.example.onelook

import android.content.Context
import androidx.core.content.edit

class UserStorage(context: Context) {

    private val preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    /**
     * Повертає збереженого користувача або null, якщо акаунт ще не створено
     */
    fun getUser(): User? {
        val name = preferences.getString(KEY_NAME, null)
        val email = preferences.getString(KEY_EMAIL, null)
        val password = preferences.getString(KEY_PASSWORD, null)
        if (name == null || email == null || password == null) {
            return null
        }
        return User(name, email, password)
    }

    /**
     * Зберігає дані акаунту в SharedPreferences
     */
    fun saveUser(user: User) {
        preferences.edit {
            putString(KEY_NAME, user.name)
            putString(KEY_EMAIL, user.email)
            putString(KEY_PASSWORD, user.password)
        }
    }

    fun isLoggedIn(): Boolean {
        return preferences.getBoolean(KEY_LOGGED_IN, false)
    }

    fun setLoggedIn(loggedIn: Boolean) {
        preferences.edit { putBoolean(KEY_LOGGED_IN, loggedIn) }
    }

    fun isOnboardingSeen(): Boolean {
        return preferences.getBoolean(KEY_ONBOARDING_SEEN, false)
    }

    fun setOnboardingSeen(seen: Boolean) {
        preferences.edit { putBoolean(KEY_ONBOARDING_SEEN, seen) }
    }

    companion object {
        private const val PREF_NAME = "user_storage"
        private const val KEY_NAME = "name"
        private const val KEY_EMAIL = "email"
        private const val KEY_PASSWORD = "password"
        private const val KEY_LOGGED_IN = "logged_in"
        private const val KEY_ONBOARDING_SEEN = "onboarding_seen"
    }
}
