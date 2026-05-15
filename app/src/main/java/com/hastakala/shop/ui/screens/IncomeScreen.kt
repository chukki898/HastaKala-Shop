package com.hastakala.shop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Today
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hastakala.shop.di.AppGraph
import com.hastakala.shop.domain.TimeRange
import com.hastakala.shop.ui.components.EmptyStateCard
import com.hastakala.shop.ui.components.StatCard
import com.hastakala.shop.ui.components.ScreenEnter
import com.hastakala.shop.ui.theme.AppGradients
import com.hastakala.shop.ui.theme.Surface2
import com.hastakala.shop.ui.viewmodel.IncomeViewModel
import com.hastakala.shop.ui.viewmodel.IncomeViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncomeScreen(onBack: () -> Unit) {
    val vm: IncomeViewModel = viewModel(
        factory = IncomeViewModelFactory(AppGraph.salesRepository(androidx.compose.ui.platform.LocalContext.current)),
    )
    val state by vm.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Income Summary") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Outlined.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
        containerColor = Color.Transparent,
    ) { inner ->
        ScreenEnter {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(AppGradients.hero)
                    .padding(inner)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text("Income by time range", style = MaterialTheme.typography.titleLarge)
                
                val totalIncome = state.todayIncome + state.weekIncome + state.monthIncome
                if (totalIncome == 0.0) {
                    EmptyStateCard(
                        title = "No income yet",
                        message = "Start adding sales to see your income tracking.",
                        icon = Icons.Outlined.Today,
                    )
                } else {
                    StatCard(
                        title = "Today",
                        value = "₹%.2f".format(state.todayIncome),
                        supporting = "Income recorded today",
                        icon = Icons.Outlined.Today,
                        gradient = AppGradients.accent,
                    )
                    StatCard(
                        title = "This Week",
                        value = "₹%.2f".format(state.weekIncome),
                        supporting = "Income since Monday",
                        icon = Icons.Outlined.DateRange,
                        gradient = AppGradients.accentWarm,
                    )
                    StatCard(
                        title = "This Month",
                        value = "₹%.2f".format(state.monthIncome),
                        supporting = "Income since 1st day",
                        icon = Icons.Outlined.CalendarMonth,
                        gradient = AppGradients.accent,
                    )
                }

                Spacer(Modifier.height(6.dp))
                RangeSelector(
                    selected = state.selectedRange,
                    onSelect = vm::select,
                )
            }
        }
    }
}

@Composable
private fun RangeSelector(
    selected: TimeRange,
    onSelect: (TimeRange) -> Unit,
) {
    Surface(color = Surface2, shape = androidx.compose.foundation.shape.RoundedCornerShape(18.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            RangeChip("Today", selected == TimeRange.TODAY, modifier = Modifier.weight(1f)) { onSelect(TimeRange.TODAY) }
            RangeChip("Week", selected == TimeRange.THIS_WEEK, modifier = Modifier.weight(1f)) { onSelect(TimeRange.THIS_WEEK) }
            RangeChip("Month", selected == TimeRange.THIS_MONTH, modifier = Modifier.weight(1f)) { onSelect(TimeRange.THIS_MONTH) }
        }
    }
}

@Composable
private fun RangeChip(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val bg = if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.22f) else Color.Transparent
    Surface(
        color = bg,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
        modifier = modifier
            .padding(2.dp),
        onClick = onClick,
    ) {
        Text(
            text,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
        )
    }
}

