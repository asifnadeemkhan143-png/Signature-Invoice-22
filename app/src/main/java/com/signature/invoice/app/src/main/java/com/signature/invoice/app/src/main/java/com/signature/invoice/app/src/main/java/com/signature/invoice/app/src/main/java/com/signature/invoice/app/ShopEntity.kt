
package com.signature.invoice

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shops")
data class ShopEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val shopName: String,
    val ownerName: String = "",
    val phone: String = "",
    val address: String = ""
)
