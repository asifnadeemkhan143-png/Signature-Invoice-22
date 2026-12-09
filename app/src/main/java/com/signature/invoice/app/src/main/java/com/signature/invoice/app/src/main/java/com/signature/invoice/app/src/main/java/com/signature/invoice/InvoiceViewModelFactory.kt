
package com.signature.invoice

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class InvoiceViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(InvoiceViewModel::class.java)) {

            val database = InvoiceDatabase.getDatabase(application)

            val repository = InvoiceRepository(
                database.invoiceDao(),
                database.productDao(),
                database.shopDao(),
                database.invoiceItemDao(),
                database.companyDao()
            )

            @Suppress("UNCHECKED_CAST")
            return InvoiceViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
