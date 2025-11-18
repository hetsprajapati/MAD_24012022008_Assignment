package com.example.myapplication.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ConsumptionDao {
    @Query("SELECT * FROM consumption_items ORDER BY date DESC, id DESC")
    fun getAllItems(): Flow<List<ConsumptionItem>>
    
    @Insert
    suspend fun insertItem(item: ConsumptionItem)
    
    @Delete
    suspend fun deleteItem(item: ConsumptionItem)
    
    @Query("SELECT * FROM consumption_items WHERE id = :id")
    suspend fun getItemById(id: Long): ConsumptionItem?
}