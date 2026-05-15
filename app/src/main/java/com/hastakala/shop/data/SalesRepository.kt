package com.hastakala.shop.data

import kotlinx.coroutines.flow.Flow

class SalesRepository(
    private val dao: SaleDao,
) {
    // Expose Flows so UI can update in real-time when Room changes.
    fun observeAllSales(): Flow<List<Sale>> = dao.observeAll()

    fun observeSalesBetween(from: Long, to: Long): Flow<List<Sale>> = dao.observeBetween(from, to)

    suspend fun addSale(productName: String, color: String, price: Double, timestamp: Long) {
        dao.insert(
            Sale(
                productName = productName,
                color = color,
                price = price,
                timestamp = timestamp,
            ),
        )
    }
}

