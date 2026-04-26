package com.example.expense_tracker_uts

import com.example.expense_tracker_uts.ui.ValidationUtils092
import org.junit.Assert.assertEquals
import org.junit.Test

class ValidationUtils092Test {
    @Test
    fun register_rejects_short_password() {
        val result = ValidationUtils092.validateRegister(
            username = "alex",
            password = "12345",
            confirmPassword = "12345"
        )

        assertEquals(ValidationUtils092.RegisterValidation092.SHORT_PASSWORD, result)
    }

    @Test
    fun register_accepts_valid_payload() {
        val result = ValidationUtils092.validateRegister(
            username = "alex092",
            password = "123456",
            confirmPassword = "123456"
        )

        assertEquals(ValidationUtils092.RegisterValidation092.VALID, result)
    }

    @Test
    fun login_rejects_blank_username() {
        val result = ValidationUtils092.validateLogin(
            username = "",
            password = "123456"
        )

        assertEquals(ValidationUtils092.LoginValidation092.EMPTY_USERNAME, result)
    }

    @Test
    fun transaction_rejects_non_positive_nominal() {
        val result = ValidationUtils092.validateTransaction(
            nominalInput = "0",
            keterangan = "Makan siang",
            tanggal = "2026-04-26"
        )

        assertEquals(ValidationUtils092.TransactionValidation092.INVALID_NOMINAL, result)
    }

    @Test
    fun transaction_accepts_valid_payload() {
        val result = ValidationUtils092.validateTransaction(
            nominalInput = "25000",
            keterangan = "Transport pulang",
            tanggal = "2026-04-26"
        )

        assertEquals(ValidationUtils092.TransactionValidation092.VALID, result)
    }
}
