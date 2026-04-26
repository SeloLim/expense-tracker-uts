package com.example.expense_tracker_uts.ui.auth

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.expense_tracker_uts.R
import com.example.expense_tracker_uts.data.AppDatabase092
import com.example.expense_tracker_uts.data.entity.User092Entity
import com.example.expense_tracker_uts.databinding.ActivityRegisterBinding
import com.example.expense_tracker_uts.ui.ValidationUtils092
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    private val database by lazy { AppDatabase092.getInstance(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbarRegister.setNavigationOnClickListener { finish() }
        binding.buttonRegister.setOnClickListener { attemptRegister() }
        binding.textLogin.setOnClickListener { finish() }
    }

    private fun attemptRegister() {
        val username = binding.inputUsername.text?.toString()?.trim().orEmpty()
        val password = binding.inputPassword.text?.toString()?.trim().orEmpty()
        val confirmPassword = binding.inputConfirmPassword.text?.toString()?.trim().orEmpty()

        when (ValidationUtils092.validateRegister(username, password, confirmPassword)) {
            ValidationUtils092.RegisterValidation092.EMPTY_USERNAME -> {
                binding.layoutUsername.error = getString(R.string.error_empty_username)
                binding.layoutPassword.error = null
                binding.layoutConfirmPassword.error = null
                return
            }

            ValidationUtils092.RegisterValidation092.EMPTY_PASSWORD -> {
                binding.layoutUsername.error = null
                binding.layoutPassword.error = getString(R.string.error_empty_password)
                binding.layoutConfirmPassword.error = null
                return
            }

            ValidationUtils092.RegisterValidation092.SHORT_PASSWORD -> {
                binding.layoutUsername.error = null
                binding.layoutPassword.error = getString(R.string.error_password_length)
                binding.layoutConfirmPassword.error = null
                return
            }

            ValidationUtils092.RegisterValidation092.PASSWORD_MISMATCH -> {
                binding.layoutUsername.error = null
                binding.layoutPassword.error = null
                binding.layoutConfirmPassword.error = getString(R.string.error_confirm_password)
                return
            }

            ValidationUtils092.RegisterValidation092.VALID -> {
                binding.layoutUsername.error = null
                binding.layoutPassword.error = null
                binding.layoutConfirmPassword.error = null
            }
        }

        lifecycleScope.launch {
            val existingUser = database.user092Dao().findByUsername(username)
            if (existingUser != null) {
                binding.layoutUsername.error = getString(R.string.error_username_taken)
                return@launch
            }

            database.user092Dao().insertUser(
                User092Entity(
                    username = username,
                    password = password
                )
            )
            Toast.makeText(this@RegisterActivity, getString(R.string.success_register), Toast.LENGTH_SHORT)
                .show()
            finish()
        }
    }
}
