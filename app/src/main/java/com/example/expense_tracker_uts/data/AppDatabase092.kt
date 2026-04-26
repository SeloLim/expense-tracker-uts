package com.example.expense_tracker_uts.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.expense_tracker_uts.data.dao.Transaction092Dao
import com.example.expense_tracker_uts.data.dao.User092Dao
import com.example.expense_tracker_uts.data.entity.Transaction092Entity
import com.example.expense_tracker_uts.data.entity.User092Entity

@Database(
    entities = [User092Entity::class, Transaction092Entity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase092 : RoomDatabase() {
    abstract fun user092Dao(): User092Dao
    abstract fun transaction092Dao(): Transaction092Dao

    companion object {
        @Volatile
        private var instance: AppDatabase092? = null

        fun getInstance(context: Context): AppDatabase092 {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase092::class.java,
                    "expense_tracker_092.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { instance = it }
            }
        }
    }
}
