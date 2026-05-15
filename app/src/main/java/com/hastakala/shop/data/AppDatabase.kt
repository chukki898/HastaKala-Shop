package com.hastakala.shop.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Sale::class],
    version = 2,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun saleDao(): SaleDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "hastakala.db",
                )
                .fallbackToDestructiveMigration()
                .addCallback(DatabaseCallback())
                .build().also { INSTANCE = it }
            }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        val dao = database.saleDao()
                        val now = System.currentTimeMillis()
                        val day = 24 * 60 * 60 * 1000L
                        dao.insert(Sale(productName = "Bag", color = "Blue", price = 450.0, timestamp = now))
                        dao.insert(Sale(productName = "Keychain", color = "Orange", price = 150.0, timestamp = now))
                        dao.insert(Sale(productName = "Bag", color = "Blue", price = 450.0, timestamp = now - 2 * day))
                        dao.insert(Sale(productName = "Bracelet", color = "Pink", price = 200.0, timestamp = now - 3 * day))
                        dao.insert(Sale(productName = "Bag", color = "Green", price = 450.0, timestamp = now - 8 * day))
                        dao.insert(Sale(productName = "Cloth Item", color = "Purple", price = 600.0, timestamp = now - 12 * day))
                        dao.insert(Sale(productName = "Keychain", color = "Blue", price = 150.0, timestamp = now - 35 * day))
                        dao.insert(Sale(productName = "Bag", color = "Pink", price = 450.0, timestamp = now - 40 * day))
                    }
                }
            }
        }
    }
}

