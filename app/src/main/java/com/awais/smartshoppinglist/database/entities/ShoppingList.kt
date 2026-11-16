package com.awais.smartshoppinglist.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "shopping_lists",
    indices = [Index("createdAt")]
)
data class ShoppingList(
    @PrimaryKey(autoGenerate = true) val listId: Int = 0,
    val name: String = "",
    val description: String = "",
    val category: String = "Other",
    val shoppingDate: Long = 0,
    val budget: Double = 0.0,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
