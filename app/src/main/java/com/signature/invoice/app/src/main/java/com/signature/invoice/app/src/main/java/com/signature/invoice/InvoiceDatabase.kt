
package com.signature.invoice

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        InvoiceEntity::class,
        ProductEntity::class,
        ShopEntity::class,
        InvoiceItemEntity::class,
        CompanyEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class InvoiceDatabase : RoomDatabase() {

    abstract fun invoiceDao(): InvoiceDao
    abstract fun productDao(): ProductDao
    abstract fun shopDao(): ShopDao
    abstract fun invoiceItemDao(): InvoiceItemDao
    abstract fun companyDao(): CompanyDao

    companion object {
        @Volatile
        private var INSTANCE: InvoiceDatabase? = null

        fun getDatabase(context: Context): InvoiceDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    InvoiceDatabase::class.java,
                    "signature_invoice_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}
