package com.example.expense_tracker_uts.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.expense_tracker_uts.data.entity.User092Entity

@Dao
interface User092Dao {
    @Insert
    suspend fun insertUser(user: User092Entity): Long

    @Query("SELECT * FROM user_092 WHERE username = :username LIMIT 1")
    suspend fun findByUsername(username: String): User092Entity?

    @Query("SELECT * FROM user_092 WHERE username = :username AND password = :password LIMIT 1")
    suspend fun login(username: String, password: String): User092Entity?
}
