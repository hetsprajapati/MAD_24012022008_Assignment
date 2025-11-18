package com.example.myapplication.repository

import com.example.myapplication.data.ConsumptionDao
import com.example.myapplication.data.ConsumptionItem
import kotlinx.coroutines.flow.Flow

class ConsumptionRepository(private val consumptionDao: ConsumptionDao) {
    
    fun getAllItems(): Flow<List<ConsumptionItem>> = consumptionDao.getAllItems()
    
    suspend fun insertItem(item: ConsumptionItem) {
        consumptionDao.insertItem(item)
    }
    
    suspend fun deleteItem(item: ConsumptionItem) {
        consumptionDao.deleteItem(item)
    }
    
    suspend fun getItemById(id: Long): ConsumptionItem? {
        return consumptionDao.getItemById(id)
    }
}