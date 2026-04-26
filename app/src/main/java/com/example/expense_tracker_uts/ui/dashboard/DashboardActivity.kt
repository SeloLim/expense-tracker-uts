package com.example.expense_tracker_uts.ui.dashboard

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.expense_tracker_uts.R
import com.example.expense_tracker_uts.data.AppDatabase092
import com.example.expense_tracker_uts.databinding.ActivityDashboardBinding
import com.example.expense_tracker_uts.session.SessionManager092
import com.example.expense_tracker_uts.ui.UiUtils092
import com.example.expense_tracker_uts.ui.auth.LoginActivity
import com.example.expense_tracker_uts.ui.transaction.TransactionListActivity
import kotlinx.coroutines.launch

class DashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDashboardBinding
    private val sessionManager by lazy { SessionManager092(this) }
    private val database by lazy { AppDatabase092.getInstance(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (!sessionManager.isLoggedIn()) {
            openLogin()
            return
        }

        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textGreeting.text = getString(
            R.string.dashboard_greeting,
            sessionManager.getUsername()
        )
        binding.buttonTransactions.setOnClickListener {
            startActivity(Intent(this, TransactionListActivity::class.java))
        }
        binding.buttonLogout.setOnClickListener { confirmLogout() }
    }

    override fun onResume() {
        super.onResume()
        if (sessionManager.isLoggedIn()) {
            refreshSummary()
        }
    }

    private fun refreshSummary() {
        val userId = sessionManager.getUserId()
        lifecycleScope.launch {
            val totalNominal = database.transaction092Dao().getTotalNominalByUser(userId)
            val transactionCount = database.transaction092Dao().getTransactionsByUser(userId, "", "").size
            binding.textTotalNominal.text = UiUtils092.formatCurrency(totalNominal)
            binding.textTransactionCount.text = getString(
                R.string.summary_transaction_count,
                transactionCount
            )
        }
    }

    private fun confirmLogout() {
        AlertDialog.Builder(this)
            .setMessage(getString(R.string.logout_confirm))
            .setPositiveButton(getString(R.string.logout)) { _, _ ->
                sessionManager.clearSession()
                openLogin()
            }
            .setNegativeButton(getString(R.string.batal), null)
            .show()
    }

    private fun openLogin() {
        startActivity(
            Intent(this, LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
        )
        finish()
    }
}
