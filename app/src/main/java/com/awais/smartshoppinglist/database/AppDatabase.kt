package com.awais.smartshoppinglist.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.awais.smartshoppinglist.database.dao.CategoryDao
import com.awais.smartshoppinglist.database.dao.ShoppingItemDao
import com.awais.smartshoppinglist.database.dao.ShoppingListDao
import com.awais.smartshoppinglist.database.entities.Category
import com.awais.smartshoppinglist.database.entities.ShoppingItem
import com.awais.smartshoppinglist.database.entities.ShoppingList

@Database(
    entities = [ShoppingList::class, ShoppingItem::class, Category::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun shoppingListDao(): ShoppingListDao
    abstract fun shoppingItemDao(): ShoppingItemDao
    abstract fun categoryDao(): CategoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "smart_shopping_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
