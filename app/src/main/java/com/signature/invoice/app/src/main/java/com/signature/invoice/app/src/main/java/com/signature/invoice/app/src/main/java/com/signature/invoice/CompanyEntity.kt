
package com.signature.invoice

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "company")
data class CompanyEntity(
    @PrimaryKey
    val id: Int = 1,
    val companyName: String = "",
    val address: String = "",
    val phone: String = "",
    val ntn: String = "",
    val logoPath: String = "",
    val invoiceFooter: String = ""
)
