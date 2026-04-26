package com.example.expense_tracker_uts.ui.transaction

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.expense_tracker_uts.data.entity.Transaction092Entity
import com.example.expense_tracker_uts.databinding.ItemTransaction092Binding
import com.example.expense_tracker_uts.ui.UiUtils092

class Transaction092Adapter(
    private val onEditClicked: (Transaction092Entity) -> Unit,
    private val onDeleteClicked: (Transaction092Entity) -> Unit
) : ListAdapter<Transaction092Entity, Transaction092Adapter.Transaction092ViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Transaction092ViewHolder {
        val binding = ItemTransaction092Binding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return Transaction092ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: Transaction092ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class Transaction092ViewHolder(
        private val binding: ItemTransaction092Binding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Transaction092Entity) {
            binding.textCategory.text = item.kategori
            binding.textDescription.text = item.keterangan
            binding.textDate.text = UiUtils092.formatDateForDisplay(item.tanggal)
            binding.textNominal.text = UiUtils092.formatCurrency(item.nominal)
            binding.buttonEdit.setOnClickListener { onEditClicked(item) }
            binding.buttonDelete.setOnClickListener { onDeleteClicked(item) }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<Transaction092Entity>() {
        override fun areItemsTheSame(
            oldItem: Transaction092Entity,
            newItem: Transaction092Entity
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: Transaction092Entity,
            newItem: Transaction092Entity
        ): Boolean = oldItem == newItem
    }
}
