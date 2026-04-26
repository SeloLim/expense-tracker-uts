package com.example.expense_tracker_uts.session

import android.content.Context

class SessionManager092(context: Context) {
    private val preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveLogin(userId: Long, username: String) {
        preferences.edit()
            .putLong(KEY_USER_ID, userId)
            .putString(KEY_USERNAME, username)
            .apply()
    }

    fun getUserId(): Long = preferences.getLong(KEY_USER_ID, NO_USER)

    fun getUsername(): String = preferences.getString(KEY_USERNAME, "").orEmpty()

    fun isLoggedIn(): Boolean = getUserId() != NO_USER

    fun clearSession() {
        preferences.edit().clear().apply()
    }

    companion object {
        private const val PREF_NAME = "expense_tracker_092_session"
        private const val NO_USER = -1L
        const val KEY_USER_ID = "session_user_id"
        const val KEY_USERNAME = "session_username"
    }
}
