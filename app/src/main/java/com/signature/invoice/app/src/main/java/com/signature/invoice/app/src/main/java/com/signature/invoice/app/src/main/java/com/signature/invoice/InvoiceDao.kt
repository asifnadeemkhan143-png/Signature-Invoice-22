
package com.signature.invoice

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface InvoiceDao {

    @Insert
    suspend fun insertInvoice(invoice: InvoiceEntity): Long

    @Update
    suspend fun updateInvoice(invoice: InvoiceEntity)

    @Delete
    suspend fun deleteInvoice(invoice: InvoiceEntity)

    @Query("SELECT * FROM invoices ORDER BY id DESC")
    fun getAllInvoices(): Flow<List<InvoiceEntity>>

    @Query("SELECT * FROM invoices WHERE invoiceNumber = :number LIMIT 1")
    suspend fun getInvoice(number: String): InvoiceEntity?

    @Query("SELECT * FROM invoices WHERE shopName LIKE '%' || :shop || '%' ORDER BY id DESC")
    fun searchInvoices(shop: String): Flow<List<InvoiceEntity>>

    @Query("DELETE FROM invoices")
    suspend fun deleteAllInvoices()
}
