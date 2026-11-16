package com.awais.smartshoppinglist.repository

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import com.awais.smartshoppinglist.database.AppDatabase
import com.awais.smartshoppinglist.database.entities.ShoppingItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

class ItemRepository(private val context: Context) {

    private val db = AppDatabase.getDatabase(context)

    suspend fun getAllItems(): List<ShoppingItem> =
        withContext(Dispatchers.IO) { db.shoppingItemDao().getAllItems().first() }

    suspend fun addItem(name: String) = withContext(Dispatchers.IO) {
        val item = ShoppingItem(
            name = name,
            quantity = 1.0,
            unit = "pcs",
            pricePerUnit = 0.0,
            totalPrice = 0.0,
            category = "Other",
            notes = "",
            isPurchased = false
        )
        db.shoppingItemDao().insertItem(item)
    }

    suspend fun toggleItem(itemId: Int, isPurchased: Boolean) = withContext(Dispatchers.IO) {
        val item = db.shoppingItemDao().getItemByIdSuspend(itemId)
        db.shoppingItemDao().updateItem(item.copy(isPurchased = isPurchased))
    }

    suspend fun deleteItem(itemId: Int) = withContext(Dispatchers.IO) {
        val item = db.shoppingItemDao().getItemByIdSuspend(itemId)
        db.shoppingItemDao().deleteItem(item)
    }

    suspend fun clearCompleted() = withContext(Dispatchers.IO) {
        val items = db.shoppingItemDao().getAllItems().first()
        items.filter { it.isPurchased }.forEach { item ->
            db.shoppingItemDao().deleteItem(item)
        }
    }

    fun getAllItemsLiveData(): LiveData<List<ShoppingItem>> =
        db.shoppingItemDao().getAllItems().asLiveData()
}
