package com.example.expense_tracker_uts.ui

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Locale

object UiUtils092 {
    private val localeIndonesia = Locale.Builder()
        .setLanguage("id")
        .setRegion("ID")
        .build()
    private val storageDateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    private val displayDateFormat = SimpleDateFormat("dd MMM yyyy", localeIndonesia)
    private val numberFormat = NumberFormat.getNumberInstance(localeIndonesia)

    fun formatCurrency(amount: Long): String = "Rp${numberFormat.format(amount)}"

    fun formatDateForDisplay(storageDate: String): String {
        return runCatching {
            val parsedDate = storageDateFormat.parse(storageDate) ?: return storageDate
            displayDateFormat.format(parsedDate)
        }.getOrDefault(storageDate)
    }

    fun formatDateForStorage(year: Int, month: Int, dayOfMonth: Int): String {
        val actualMonth = month + 1
        return String.format(Locale.US, "%04d-%02d-%02d", year, actualMonth, dayOfMonth)
    }
}
