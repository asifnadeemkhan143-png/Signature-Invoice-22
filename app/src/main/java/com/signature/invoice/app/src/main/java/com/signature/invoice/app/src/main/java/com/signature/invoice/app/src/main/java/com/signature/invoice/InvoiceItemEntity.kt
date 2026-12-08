
package com.signature.invoice

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "invoice_items")
data class InvoiceItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val invoiceId: Int,
    val productName: String,
    val quantity: Double,
    val rate: Double,
    val amount: Double
)
