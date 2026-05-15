package com.hastakala.shop.di

import android.content.Context
import com.hastakala.shop.data.AppDatabase
import com.hastakala.shop.data.SalesRepository

object AppGraph {
    @Volatile private var repository: SalesRepository? = null

    fun salesRepository(context: Context): SalesRepository =
        repository ?: synchronized(this) {
            repository ?: SalesRepository(AppDatabase.get(context).saleDao()).also { repository = it }
        }
}

