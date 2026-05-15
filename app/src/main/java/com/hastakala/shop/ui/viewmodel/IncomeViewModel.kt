package com.hastakala.shop.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hastakala.shop.data.SalesRepository
import com.hastakala.shop.domain.TimeRange
import com.hastakala.shop.domain.TimeRangeCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class IncomeUiState(
    val todayIncome: Double = 0.0,
    val weekIncome: Double = 0.0,
    val monthIncome: Double = 0.0,
    val selectedRange: TimeRange = TimeRange.TODAY,
)

class IncomeViewModel(
    private val repository: SalesRepository,
) : ViewModel() {
    private val nowMillis = MutableStateFlow(System.currentTimeMillis())
    private val selectedRange = MutableStateFlow(TimeRange.TODAY)

    val uiState: StateFlow<IncomeUiState> =
        combine(
            repository.observeAllSales(),
            selectedRange,
        ) { allSales, range ->
            val now = nowMillis.value
            val todayIncome = allSales.filter { TimeRangeCalculator.isToday(it.timestamp) }.sumOf { it.price }
            val weekIncome = allSales.filter { TimeRangeCalculator.isThisWeek(it.timestamp) }.sumOf { it.price }
            val monthIncome = allSales.filter { TimeRangeCalculator.isThisMonth(it.timestamp) }.sumOf { it.price }

            IncomeUiState(
                todayIncome = todayIncome,
                weekIncome = weekIncome,
                monthIncome = monthIncome,
                selectedRange = range,
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), IncomeUiState())

    fun select(range: TimeRange) {
        selectedRange.value = range
    }
}

