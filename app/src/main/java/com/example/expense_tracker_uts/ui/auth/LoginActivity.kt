package com.example.expense_tracker_uts.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.expense_tracker_uts.R
import com.example.expense_tracker_uts.data.AppDatabase092
import com.example.expense_tracker_uts.databinding.ActivityLoginBinding
import com.example.expense_tracker_uts.session.SessionManager092
import com.example.expense_tracker_uts.ui.ValidationUtils092
import com.example.expense_tracker_uts.ui.dashboard.DashboardActivity
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private val sessionManager by lazy { SessionManager092(this) }
    private val database by lazy { AppDatabase092.getInstance(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (sessionManager.isLoggedIn()) {
            openDashboard()
            return
        }

        binding.buttonLogin.setOnClickListener { attemptLogin() }
        binding.textRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun attemptLogin() {
        val username = binding.inputUsername.text?.toString()?.trim().orEmpty()
        val password = binding.inputPassword.text?.toString()?.trim().orEmpty()

        when (ValidationUtils092.validateLogin(username, password)) {
            ValidationUtils092.LoginValidation092.EMPTY_USERNAME -> {
                binding.layoutUsername.error = getString(R.string.error_empty_username)
                binding.layoutPassword.error = null
                return
            }

            ValidationUtils092.LoginValidation092.EMPTY_PASSWORD -> {
                binding.layoutUsername.error = null
                binding.layoutPassword.error = getString(R.string.error_empty_password)
                return
            }

            ValidationUtils092.LoginValidation092.VALID -> {
                binding.layoutUsername.error = null
                binding.layoutPassword.error = null
            }
        }

        lifecycleScope.launch {
            val user = database.user092Dao().login(username, password)
            if (user == null) {
                Toast.makeText(
                    this@LoginActivity,
                    getString(R.string.error_invalid_login),
                    Toast.LENGTH_SHORT
                ).show()
                return@launch
            }

            sessionManager.saveLogin(user.id, user.username)
            openDashboard()
        }
    }

    private fun openDashboard() {
        startActivity(
            Intent(this, DashboardActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
        )
        finish()
    }
}
