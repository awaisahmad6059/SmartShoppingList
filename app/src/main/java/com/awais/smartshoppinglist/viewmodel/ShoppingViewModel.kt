package com.awais.smartshoppinglist.viewmodel

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.awais.smartshoppinglist.database.entities.ShoppingItem
import com.awais.smartshoppinglist.repository.ItemRepository
import kotlinx.coroutines.launch

class ShoppingViewModel(application: Application) : androidx.lifecycle.AndroidViewModel(application) {

    private val repo = ItemRepository(application)

    val items: MutableLiveData<List<ShoppingItem>> = MutableLiveData()

    init {
        loadItems()
    }

    fun loadItems() {
        viewModelScope.launch {
            val list = repo.getAllItems()
            items.value = list
        }
    }

    fun addItem(name: String) {
        viewModelScope.launch {
            repo.addItem(name)
            loadItems()
        }
    }

    fun toggleItem(item: ShoppingItem, isPurchased: Boolean) {
        viewModelScope.launch {
            repo.toggleItem(item.itemId, isPurchased)
            loadItems()
        }
    }

    fun deleteItem(item: ShoppingItem) {
        viewModelScope.launch {
            repo.deleteItem(item.itemId)
            loadItems()
        }
    }

    fun clearCompleted() {
        viewModelScope.launch {
            repo.clearCompleted()
            loadItems()
        }
    }
}
