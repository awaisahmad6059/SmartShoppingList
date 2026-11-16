package com.awais.smartshoppinglist.database.entities

data class ShoppingListWithItems(
    val shoppingList: ShoppingList,
    val items: List<ShoppingItem>
)

data class ListSummary(
    val listId: Int,
    val name: String,
    val itemCount: Int,
    val purchasedCount: Int,
    val totalEstimated: Double,
    val totalPurchased: Double,
    val budget: Double,
    val isCompleted: Boolean
)
