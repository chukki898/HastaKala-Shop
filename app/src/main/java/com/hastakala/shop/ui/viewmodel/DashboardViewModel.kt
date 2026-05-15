package com.hastakala.shop.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hastakala.shop.data.Sale
import com.hastakala.shop.data.SalesRepository
import com.hastakala.shop.domain.BestHighlight
import com.hastakala.shop.domain.LabeledCount
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class DashboardUiState(
    val totalSales: Int = 0,
    val totalIncome: Double = 0.0,
    val bestSeller: BestHighlight? = null,
    val topRevenueProduct: BestHighlight? = null,
    val productCounts: List<LabeledCount> = emptyList(),
    val colorCounts: List<LabeledCount> = emptyList(),
    val insights: List<String> = emptyList(),
    val suggestions: List<String> = emptyList(),
)

class DashboardViewModel(
    repository: SalesRepository,
) : ViewModel() {
    val uiState: StateFlow<DashboardUiState> =
        repository.observeAllSales()
            .map { sales -> sales.toDashboardUiState() }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DashboardUiState())
}

private fun List<Sale>.toDashboardUiState(): DashboardUiState {
    val totalCount = size
    val productCounts = groupBy { it.productName }
        .map { (k, v) -> LabeledCount(k, v.size, if (totalCount > 0) (v.size * 100) / totalCount else 0) }
        .sortedByDescending { it.count }

    val colorCounts = groupBy { it.color }
        .map { (k, v) -> LabeledCount(k, v.size, if (totalCount > 0) (v.size * 100) / totalCount else 0) }
        .sortedByDescending { it.count }

    val bestProduct = productCounts.firstOrNull()
    val bestColor = colorCounts.firstOrNull()
    val worstProduct = productCounts.lastOrNull()

    val highlight =
        when {
            bestProduct == null -> null
            bestColor == null -> BestHighlight(
                title = "Best Seller",
                value = bestProduct.label,
                supporting = "${bestProduct.count} sales",
            )
            else -> BestHighlight(
                title = "Best Seller",
                value = bestProduct.label,
                supporting = "${bestProduct.count} sales • Top color: ${bestColor.label}",
            )
        }

    val productRevenues = groupBy { it.productName }
        .map { (k, v) -> k to v.sumOf { it.price } }
        .sortedByDescending { it.second }
    val topRevenue = productRevenues.firstOrNull()

    val topRevenueHighlight = topRevenue?.let {
        BestHighlight(
            title = "Top Revenue",
            value = it.first,
            supporting = "₹%.2f generated".format(it.second),
        )
    }

    val totalIncome = sumOf { it.price }
    val insights = mutableListOf<String>()
    val suggestions = mutableListOf<String>()

    if (totalCount < 5) {
        insights.add("Add more sales (>= 5) to see meaningful insights")
    } else if (bestColor != null && bestProduct != null) {
        val topColorPercentText = if (bestColor.percentage < 100) " (${bestColor.percentage}%)" else ""
        insights.add("${bestColor.label} items are trending$topColorPercentText")

        if (bestProduct.percentage > 50 && bestProduct.percentage < 100) {
            insights.add("High demand: ${bestProduct.label}s are dominating sales")
        } else {
            insights.add("${bestProduct.label} is your best-selling product")
        }

        if (worstProduct != null && worstProduct.percentage < 10) {
            insights.add("Low demand for ${worstProduct.label}s")
        }

        suggestions.add("Make more of ${bestColor.label} ${bestProduct.label}s")
        if (worstProduct != null && worstProduct.label != bestProduct.label) {
            suggestions.add("Reduce production of low-selling items like ${worstProduct.label}s")
        }
    }

    return DashboardUiState(
        totalSales = totalCount,
        totalIncome = totalIncome,
        bestSeller = highlight,
        topRevenueProduct = topRevenueHighlight,
        productCounts = productCounts,
        colorCounts = colorCounts,
        insights = insights,
        suggestions = suggestions,
    )
}

