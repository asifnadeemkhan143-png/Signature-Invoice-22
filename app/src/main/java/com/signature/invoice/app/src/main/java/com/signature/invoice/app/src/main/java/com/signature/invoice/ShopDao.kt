
package com.signature.invoice

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ShopDao {

    @Insert
    suspend fun insert(shop: ShopEntity)

    @Update
    suspend fun update(shop: ShopEntity)

    @Delete
    suspend fun delete(shop: ShopEntity)

    @Query("SELECT * FROM shops ORDER BY shopName ASC")
    fun getAll(): Flow<List<ShopEntity>>

    @Query("SELECT * FROM shops WHERE shopName LIKE '%' || :query || '%'")
    fun search(query: String): Flow<List<ShopEntity>>
}
