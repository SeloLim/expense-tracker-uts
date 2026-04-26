package com.example.expense_tracker_uts.ui.transaction

import android.content.Context
import com.example.expense_tracker_uts.R

object ExpenseCategories092 {
    val categories = listOf(
        "Makanan",
        "Transport",
        "Belanja",
        "Tagihan",
        "Hiburan",
        "Kesehatan",
        "Pendidikan",
        "Lainnya"
    )

    fun withAllCategory(context: Context): List<String> {
        return listOf(context.getString(R.string.semua_kategori)) + categories
    }
}
