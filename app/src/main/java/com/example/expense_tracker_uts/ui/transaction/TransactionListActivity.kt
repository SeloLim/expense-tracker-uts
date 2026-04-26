package com.example.expense_tracker_uts.ui.transaction

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expense_tracker_uts.R
import com.example.expense_tracker_uts.data.AppDatabase092
import com.example.expense_tracker_uts.data.entity.Transaction092Entity
import com.example.expense_tracker_uts.databinding.ActivityTransactionListBinding
import com.example.expense_tracker_uts.session.SessionManager092
import com.example.expense_tracker_uts.ui.UiUtils092
import kotlinx.coroutines.launch

class TransactionListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTransactionListBinding
    private val sessionManager by lazy { SessionManager092(this) }
    private val database by lazy { AppDatabase092.getInstance(applicationContext) }
    private val adapter by lazy {
        Transaction092Adapter(
            onEditClicked = { openTransactionForm(it.id) },
            onDeleteClicked = { confirmDelete(it) }
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (!sessionManager.isLoggedIn()) {
            finish()
            return
        }

        binding = ActivityTransactionListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbarTransactions.setNavigationOnClickListener { finish() }
        binding.recyclerTransactions.layoutManager = LinearLayoutManager(this)
        binding.recyclerTransactions.adapter = adapter
        binding.buttonAddTransaction.setOnClickListener { openTransactionForm() }

        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            ExpenseCategories092.withAllCategory(this)
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.spinnerCategory.adapter = spinnerAdapter
        binding.spinnerCategory.setSelection(0, false)
        binding.spinnerCategory.setOnItemSelectedListener(SimpleItemSelectedListener092 {
            refreshTransactions()
        })
        binding.inputSearch.doAfterTextChanged { refreshTransactions() }
    }

    override fun onResume() {
        super.onResume()
        refreshTransactions()
    }

    private fun refreshTransactions() {
        val userId = sessionManager.getUserId()
        val selectedCategory = binding.spinnerCategory.selectedItem?.toString().orEmpty()
        val filterValue = if (selectedCategory == getString(R.string.semua_kategori)) "" else selectedCategory
        val searchValue = binding.inputSearch.text?.toString()?.trim().orEmpty()

        lifecycleScope.launch {
            val transactions = database.transaction092Dao().getTransactionsByUser(
                userId = userId,
                selectedCategory = filterValue,
                searchQuery = searchValue
            )
            val total = transactions.sumOf { it.nominal }
            adapter.submitList(transactions)
            binding.textSummary.text = getString(
                R.string.summary_transaction_count,
                transactions.size
            )
            binding.textSummaryTotal.text = UiUtils092.formatCurrency(total)
            binding.textEmpty.visibility = if (transactions.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun confirmDelete(transaction: Transaction092Entity) {
        AlertDialog.Builder(this)
            .setMessage(getString(R.string.konfirmasi_hapus))
            .setPositiveButton(getString(R.string.ya_hapus)) { _, _ ->
                lifecycleScope.launch {
                    database.transaction092Dao().deleteTransaction(transaction)
                    Toast.makeText(
                        this@TransactionListActivity,
                        getString(R.string.success_delete_transaction),
                        Toast.LENGTH_SHORT
                    ).show()
                    refreshTransactions()
                }
            }
            .setNegativeButton(getString(R.string.batal), null)
            .show()
    }

    private fun openTransactionForm(transactionId: Long? = null) {
        startActivity(
            Intent(this, TransactionFormActivity::class.java).apply {
                if (transactionId != null) {
                    putExtra(TransactionFormActivity.EXTRA_TRANSACTION_ID, transactionId)
                }
            }
        )
    }
}
