package com.signature.invoice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class InvoiceViewModel(
    private val repository: InvoiceRepository
) : ViewModel() {

    val invoices = repository.getAllInvoices().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    val company = repository.getCompany().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        null
    )

    fun saveInvoice(invoice: InvoiceEntity) {
        viewModelScope.launch {
            repository.saveInvoice(invoice)
        }
    }

    fun updateInvoice(invoice: InvoiceEntity) {
        viewModelScope.launch {
            repository.updateInvoice(invoice)
        }
    }

    fun deleteInvoice(invoice: InvoiceEntity) {
        viewModelScope.launch {
            repository.deleteInvoice(invoice)
        }
    }

    fun saveCompany(company: CompanyEntity) {
        viewModelScope.launch {
            repository.saveCompany(company)
        }
    }
}
