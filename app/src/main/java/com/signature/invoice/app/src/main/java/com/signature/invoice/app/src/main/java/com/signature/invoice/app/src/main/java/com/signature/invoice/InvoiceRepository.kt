
package com.signature.invoice

import kotlinx.coroutines.flow.Flow

class InvoiceRepository(
    private val invoiceDao: InvoiceDao,
    private val productDao: ProductDao,
    private val shopDao: ShopDao,
    private val invoiceItemDao: InvoiceItemDao
private val companyDao: CompanyDao) {
    fun getAllInvoices(): Flow<List<InvoiceEntity>> {
        return invoiceDao.getAllInvoices()
    }

    suspend fun saveInvoice(invoice: InvoiceEntity): Long {
        return invoiceDao.insert(invoice)
    }

    suspend fun updateInvoice(invoice: InvoiceEntity) {
        invoiceDao.update(invoice)
  fun getCompany() = companyDao.getCompany()

suspend fun saveCompany(company: CompanyEntity) = companyDao.saveCompany(company)  }

    suspend fun deleteInvoice(invoice: InvoiceEntity) {
        invoiceDao.delete(invoice)
    }

    fun getAllProducts() = productDao.getAllProducts()

    fun getAllShops() = shopDao.getAllShops()
}
