
package com.signature.invoice

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "invoices")
data class InvoiceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val invoiceNumber: String,
    val shopName: String,
    val invoiceDate: String,
    val productsTotal: Double,
    val percentage: Double,
    val percentageAmount: Double,
    val grandTotal: Double
)
