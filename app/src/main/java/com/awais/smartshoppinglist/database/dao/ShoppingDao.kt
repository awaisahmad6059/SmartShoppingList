package com.awais.smartshoppinglist.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.awais.smartshoppinglist.database.entities.Category
import com.awais.smartshoppinglist.database.entities.ListSummary
import com.awais.smartshoppinglist.database.entities.ShoppingList
import com.awais.smartshoppinglist.database.entities.ShoppingListWithItems
import com.awais.smartshoppinglist.database.entities.ShoppingItem
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {
    @Query("SELECT * FROM categories ORDER BY id")
    fun getAllCategories(): Flow<List<Category>>

    @Query("SELECT * FROM categories WHERE id = :id")
    fun getCategoryById(id: Int): Flow<Category>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertCategory(category: Category)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertCategories(categories: List<Category>)

    @Delete
    fun deleteCategory(category: Category)
}

@Dao
interface ShoppingListDao {
    @Query("SELECT * FROM shopping_lists ORDER BY createdAt DESC")
    fun getAllLists(): Flow<List<ShoppingList>>

    @Query("SELECT * FROM shopping_lists WHERE isCompleted = 0 ORDER BY createdAt DESC")
    fun getActiveLists(): Flow<List<ShoppingList>>

    @Query("SELECT * FROM shopping_lists WHERE isCompleted = 1 ORDER BY createdAt DESC")
    fun getCompletedLists(): Flow<List<ShoppingList>>

    @Query("SELECT * FROM shopping_lists WHERE listId = :listId")
    fun getListById(listId: Int): Flow<ShoppingList>

    @Query("""
        SELECT sl.listId, sl.name,
               COUNT(si.itemId) as itemCount,
               SUM(CASE WHEN si.isPurchased = 1 THEN 1 ELSE 0 END) as purchasedCount,
               COALESCE(SUM(si.totalPrice), 0) as totalEstimated,
               COALESCE(SUM(CASE WHEN si.isPurchased = 1 THEN si.totalPrice ELSE 0 END), 0) as totalPurchased,
               sl.budget,
               sl.isCompleted
        FROM shopping_lists sl
        LEFT JOIN shopping_items si ON sl.listId = si.listId
        WHERE sl.listId = :listId
        GROUP BY sl.listId
    """)
    fun getListSummary(listId: Int): Flow<ListSummary>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertList(list: ShoppingList): Long

    @Update
    fun updateList(list: ShoppingList)

    @Delete
    fun deleteList(list: ShoppingList)

    @Query("DELETE FROM shopping_lists")
    fun deleteAllLists()
}

@Dao
interface ShoppingItemDao {
    @Query("SELECT * FROM shopping_items ORDER BY createdAt DESC")
    fun getAllItems(): Flow<List<ShoppingItem>>

    @Query("SELECT * FROM shopping_items WHERE listId = :listId ORDER BY createdAt DESC")
    fun getItemsByList(listId: Int): Flow<List<ShoppingItem>>

    @Query("SELECT * FROM shopping_items WHERE itemId = :itemId")
    suspend fun getItemByIdSuspend(itemId: Int): ShoppingItem

    @Query("""
        SELECT * FROM shopping_items
        WHERE listId = :listId AND isPurchased = 0
        ORDER BY createdAt DESC
    """)
    fun getUnpurchasedItems(listId: Int): Flow<List<ShoppingItem>>

    @Query("""
        SELECT * FROM shopping_items
        WHERE listId = :listId AND isPurchased = 1
        ORDER BY createdAt DESC
    """)
    fun getPurchasedItems(listId: Int): Flow<List<ShoppingItem>>

    @Query("""
        SELECT * FROM shopping_items
        WHERE listId = :listId AND name LIKE :query
        ORDER BY createdAt DESC
    """)
    fun searchItems(listId: Int, query: String): Flow<List<ShoppingItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertItem(item: ShoppingItem): Long

    @Update
    fun updateItem(item: ShoppingItem)

    @Delete
    fun deleteItem(item: ShoppingItem)

    @Query("DELETE FROM shopping_items WHERE listId = :listId")
    fun deleteItemsByList(listId: Int)

    @Query("DELETE FROM shopping_items")
    fun deleteAllItems()
}
