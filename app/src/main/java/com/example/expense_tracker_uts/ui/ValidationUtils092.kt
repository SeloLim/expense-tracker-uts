package com.example.expense_tracker_uts.ui

object ValidationUtils092 {
    enum class LoginValidation092 {
        VALID,
        EMPTY_USERNAME,
        EMPTY_PASSWORD
    }

    enum class RegisterValidation092 {
        VALID,
        EMPTY_USERNAME,
        EMPTY_PASSWORD,
        SHORT_PASSWORD,
        PASSWORD_MISMATCH
    }

    enum class TransactionValidation092 {
        VALID,
        EMPTY_KETERANGAN,
        EMPTY_NOMINAL,
        INVALID_NOMINAL,
        EMPTY_TANGGAL
    }

    fun validateLogin(username: String, password: String): LoginValidation092 {
        return when {
            username.isBlank() -> LoginValidation092.EMPTY_USERNAME
            password.isBlank() -> LoginValidation092.EMPTY_PASSWORD
            else -> LoginValidation092.VALID
        }
    }

    fun validateRegister(
        username: String,
        password: String,
        confirmPassword: String
    ): RegisterValidation092 {
        return when {
            username.isBlank() -> RegisterValidation092.EMPTY_USERNAME
            password.isBlank() -> RegisterValidation092.EMPTY_PASSWORD
            password.length < 6 -> RegisterValidation092.SHORT_PASSWORD
            password != confirmPassword -> RegisterValidation092.PASSWORD_MISMATCH
            else -> RegisterValidation092.VALID
        }
    }

    fun validateTransaction(
        nominalInput: String,
        keterangan: String,
        tanggal: String
    ): TransactionValidation092 {
        return when {
            nominalInput.isBlank() -> TransactionValidation092.EMPTY_NOMINAL
            nominalInput.toLongOrNull() == null || nominalInput.toLong() <= 0 -> {
                TransactionValidation092.INVALID_NOMINAL
            }
            keterangan.isBlank() -> TransactionValidation092.EMPTY_KETERANGAN
            tanggal.isBlank() -> TransactionValidation092.EMPTY_TANGGAL
            else -> TransactionValidation092.VALID
        }
    }
}
