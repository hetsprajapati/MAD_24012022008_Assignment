package com.example.myapplication.data

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context

@Database(
    entities = [ConsumptionItem::class],
    version = 1,
    exportSchema = false
)
abstract class ConsumptionDatabase : RoomDatabase() {
    abstract fun consumptionDao(): ConsumptionDao
    
    companion object {
        @Volatile
        private var INSTANCE: ConsumptionDatabase? = null
        
        fun getDatabase(context: Context): ConsumptionDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ConsumptionDatabase::class.java,
                    "consumption_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}