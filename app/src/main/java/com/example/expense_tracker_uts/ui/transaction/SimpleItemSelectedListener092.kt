package com.example.expense_tracker_uts.ui.transaction

import android.view.View
import android.widget.AdapterView

class SimpleItemSelectedListener092(
    private val onSelected: () -> Unit
) : AdapterView.OnItemSelectedListener {
    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
        onSelected()
    }

    override fun onNothingSelected(parent: AdapterView<*>?) = Unit
}
