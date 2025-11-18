package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.ConsumptionDatabase
import com.example.myapplication.data.ConsumptionItem
import com.example.myapplication.repository.ConsumptionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ConsumptionViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: ConsumptionRepository
    
    private val _items = MutableStateFlow<List<ConsumptionItem>>(emptyList())
    val items: StateFlow<List<ConsumptionItem>> = _items.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    init {
        val consumptionDao = ConsumptionDatabase.getDatabase(application).consumptionDao()
        repository = ConsumptionRepository(consumptionDao)
        
        viewModelScope.launch {
            repository.getAllItems().collect { itemsList ->
                _items.value = itemsList
            }
        }
    }
    
    fun addItem(title: String, amount: Double, category: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val item = ConsumptionItem(
                    title = title,
                    amount = amount,
                    category = category
                )
                repository.insertItem(item)
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun deleteItem(item: ConsumptionItem) {
        viewModelScope.launch {
            repository.deleteItem(item)
        }
    }
}