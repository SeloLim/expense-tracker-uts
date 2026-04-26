package com.example.expense_tracker_uts.ui.transaction

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.expense_tracker_uts.R
import com.example.expense_tracker_uts.data.AppDatabase092
import com.example.expense_tracker_uts.data.entity.Transaction092Entity
import com.example.expense_tracker_uts.databinding.ActivityTransactionFormBinding
import com.example.expense_tracker_uts.session.SessionManager092
import com.example.expense_tracker_uts.ui.UiUtils092
import com.example.expense_tracker_uts.ui.ValidationUtils092
import kotlinx.coroutines.launch
import java.util.Calendar

class TransactionFormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTransactionFormBinding
    private val sessionManager by lazy { SessionManager092(this) }
    private val database by lazy { AppDatabase092.getInstance(applicationContext) }
    private val transactionId by lazy { intent.getLongExtra(EXTRA_TRANSACTION_ID, INVALID_ID) }
    private val isEditMode by lazy { transactionId != INVALID_ID }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (!sessionManager.isLoggedIn()) {
            finish()
            return
        }

        binding = ActivityTransactionFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val categoryAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            ExpenseCategories092.categories
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.spinnerCategory.adapter = categoryAdapter
        binding.toolbarTransactionForm.title = getString(
            if (isEditMode) R.string.transaction_form_title_edit else R.string.transaction_form_title_add
        )
        binding.toolbarTransactionForm.setNavigationOnClickListener { finish() }
        binding.inputTanggal.setOnClickListener { showDatePicker() }
        binding.buttonSave.setOnClickListener { saveTransaction() }

        if (isEditMode) {
            loadTransaction()
        }
    }

    private fun loadTransaction() {
        lifecycleScope.launch {
            val transaction = database.transaction092Dao().getTransactionByIdForUser(
                transactionId = transactionId,
                userId = sessionManager.getUserId()
            ) ?: run {
                finish()
                return@launch
            }

            val categoryIndex = ExpenseCategories092.categories.indexOf(transaction.kategori)
            if (categoryIndex >= 0) {
                binding.spinnerCategory.setSelection(categoryIndex)
            }
            binding.inputNominal.setText(transaction.nominal.toString())
            binding.inputKeterangan.setText(transaction.keterangan)
            binding.inputTanggal.setText(transaction.tanggal)
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                binding.inputTanggal.setText(
                    UiUtils092.formatDateForStorage(year, month, dayOfMonth)
                )
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun saveTransaction() {
        val nominalInput = binding.inputNominal.text?.toString()?.trim().orEmpty()
        val keterangan = binding.inputKeterangan.text?.toString()?.trim().orEmpty()
        val tanggal = binding.inputTanggal.text?.toString()?.trim().orEmpty()

        when (ValidationUtils092.validateTransaction(nominalInput, keterangan, tanggal)) {
            ValidationUtils092.TransactionValidation092.EMPTY_NOMINAL -> {
                binding.layoutNominal.error = getString(R.string.error_empty_nominal)
                binding.layoutKeterangan.error = null
                binding.layoutTanggal.error = null
                return
            }

            ValidationUtils092.TransactionValidation092.INVALID_NOMINAL -> {
                binding.layoutNominal.error = getString(R.string.error_invalid_nominal)
                binding.layoutKeterangan.error = null
                binding.layoutTanggal.error = null
                return
            }

            ValidationUtils092.TransactionValidation092.EMPTY_KETERANGAN -> {
                binding.layoutNominal.error = null
                binding.layoutKeterangan.error = getString(R.string.error_empty_keterangan)
                binding.layoutTanggal.error = null
                return
            }

            ValidationUtils092.TransactionValidation092.EMPTY_TANGGAL -> {
                binding.layoutNominal.error = null
                binding.layoutKeterangan.error = null
                binding.layoutTanggal.error = getString(R.string.error_empty_tanggal)
                return
            }

            ValidationUtils092.TransactionValidation092.VALID -> {
                binding.layoutNominal.error = null
                binding.layoutKeterangan.error = null
                binding.layoutTanggal.error = null
            }
        }

        val nominal = nominalInput.toLong()
        val transaction = Transaction092Entity(
            id = if (isEditMode) transactionId else 0,
            userId = sessionManager.getUserId(),
            kategori = binding.spinnerCategory.selectedItem?.toString().orEmpty(),
            nominal = nominal,
            keterangan = keterangan,
            tanggal = tanggal
        )

        lifecycleScope.launch {
            if (isEditMode) {
                database.transaction092Dao().updateTransaction(transaction)
            } else {
                database.transaction092Dao().insertTransaction(transaction)
            }
            Toast.makeText(
                this@TransactionFormActivity,
                getString(R.string.success_save_transaction),
                Toast.LENGTH_SHORT
            ).show()
            finish()
        }
    }

    companion object {
        const val EXTRA_TRANSACTION_ID = "transaction_id"
        private const val INVALID_ID = -1L
    }
}
