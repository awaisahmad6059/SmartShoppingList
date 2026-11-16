package com.awais.smartshoppinglist.database.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(
    tableName = "shopping_items",
    indices = [Index("listId"), Index("isPurchased")]
)
data class ShoppingItem(
    @PrimaryKey(autoGenerate = true) val itemId: Int = 0,
    val listId: Int = 0,
    val name: String = "",
    val quantity: Double = 1.0,
    val unit: String = "pcs",
    val pricePerUnit: Double = 0.0,
    val totalPrice: Double = 0.0,
    val category: String = "Other",
    val notes: String = "",
    val isPurchased: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) : Serializable
