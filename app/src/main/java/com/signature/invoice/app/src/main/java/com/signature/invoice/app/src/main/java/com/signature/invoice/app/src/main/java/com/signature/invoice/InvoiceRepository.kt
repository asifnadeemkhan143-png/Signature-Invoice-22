
package com.signature.invoice

import kotlinx.coroutines.flow.Flow

class InvoiceRepository(
    private val invoiceDao: InvoiceDao,
    private val productDao: ProductDao,
    private val shopDao: ShopDao,
    private val invoiceItemDao: InvoiceItemDao,
    private val companyDao: CompanyDao
) {
    fun getAllInvoices(): Flow<List<InvoiceEntity>> =
        invoiceDao.getAllInvoices()

    suspend fun saveInvoice(invoice: InvoiceEntity): Long =
        invoiceDao.insertInvoice(invoice)

    suspend fun saveInvoiceItems(items: List<InvoiceItemEntity>) {
        invoiceItemDao.insertItems(items)
    }

    suspend fun getInvoiceItems(invoiceId: Int) =
        invoiceItemDao.getItems(invoiceId)

    suspend fun deleteInvoiceItems(invoiceId: Int) {
        invoiceItemDao.deleteItems(invoiceId)
    }

    suspend fun updateInvoice(invoice: InvoiceEntity) =
        invoiceDao.updateInvoice(invoice)

    suspend fun deleteInvoice(invoice: InvoiceEntity) {
        invoiceItemDao.deleteItems(invoice.id)
        invoiceDao.deleteInvoice(invoice)
    }

    fun getCompany() = companyDao.getCompany()

    suspend fun saveCompany(company: CompanyEntity) =
        companyDao.saveCompany(company)

    fun getAllProducts() = productDao.getAll()

    fun getAllShops() = shopDao.getAllShops()

    suspend fun saveProduct(product: ProductEntity) =
        productDao.insert(product)

    suspend fun updateProduct(product: ProductEntity) =
        productDao.update(product)

    suspend fun deleteProduct(product: ProductEntity) =
        productDao.delete(product)

    suspend fun saveShop(shop: ShopEntity) =
        shopDao.insert(shop)

    suspend fun updateShop(shop: ShopEntity) =
        shopDao.update(shop)

    suspend fun deleteShop(shop: ShopEntity) =
        shopDao.delete(shop)
}
