package com.example.expense_tracker_uts.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "user_092",
    indices = [Index(value = ["username"], unique = true)]
)
data class User092Entity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val username: String,
    val password: String
)
