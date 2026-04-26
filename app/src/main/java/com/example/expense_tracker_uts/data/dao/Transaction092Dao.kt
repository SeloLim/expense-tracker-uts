package com.example.expense_tracker_uts.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.expense_tracker_uts.data.entity.Transaction092Entity

@Dao
interface Transaction092Dao {
    @Insert
    suspend fun insertTransaction(transaction: Transaction092Entity): Long

    @Update
    suspend fun updateTransaction(transaction: Transaction092Entity)

    @Delete
    suspend fun deleteTransaction(transaction: Transaction092Entity)

    @Query(
        """
        SELECT * FROM transaction_092
        WHERE user_id = :userId
          AND (:selectedCategory = '' OR kategori = :selectedCategory)
          AND (
              :searchQuery = ''
              OR kategori LIKE '%' || :searchQuery || '%'
              OR keterangan LIKE '%' || :searchQuery || '%'
          )
        ORDER BY tanggal DESC, id DESC
        """
    )
    suspend fun getTransactionsByUser(
        userId: Long,
        selectedCategory: String,
        searchQuery: String
    ): List<Transaction092Entity>

    @Query("SELECT * FROM transaction_092 WHERE id = :transactionId AND user_id = :userId LIMIT 1")
    suspend fun getTransactionByIdForUser(transactionId: Long, userId: Long): Transaction092Entity?

    @Query("SELECT COALESCE(SUM(nominal), 0) FROM transaction_092 WHERE user_id = :userId")
    suspend fun getTotalNominalByUser(userId: Long): Long
}
