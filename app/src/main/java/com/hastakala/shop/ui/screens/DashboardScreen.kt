package com.hastakala.shop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.AutoGraph
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import com.hastakala.shop.ui.components.BarChartCard
import com.hastakala.shop.ui.components.EmptyStateCard
import com.hastakala.shop.ui.components.PieChartCard
import com.hastakala.shop.ui.components.ScreenEnter
import com.hastakala.shop.ui.components.StatCard
import com.hastakala.shop.ui.theme.AccentBlue
import com.hastakala.shop.ui.theme.AccentOrange
import com.hastakala.shop.ui.theme.AccentPink
import com.hastakala.shop.ui.theme.AccentPurple
import com.hastakala.shop.ui.theme.AppGradients
import com.hastakala.shop.ui.viewmodel.DashboardViewModel
import com.hastakala.shop.ui.viewmodel.DashboardViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(onBack: () -> Unit) {
    val vm: DashboardViewModel = viewModel(
        factory = DashboardViewModelFactory(AppGraph.salesRepository(androidx.compose.ui.platform.LocalContext.current)),
    )
    val state by vm.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Analytics") },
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
                Text("Based on recent sales data", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                
                if (state.totalSales == 0) {
                    EmptyStateCard(
                        title = "No sales yet",
                        message = "Add a sale to unlock your dashboard charts and insights.",
                        icon = Icons.Outlined.AutoGraph,
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("When you add sales, you’ll see:", style = MaterialTheme.typography.titleLarge)
                    Text("- Best seller\n- Color distribution\n- Product sales bars", style = MaterialTheme.typography.bodyMedium)
                    return@Column
                }

                if (state.totalIncome > 0) {
                    StatCard(
                        title = "Total Income",
                        value = "₹%.2f".format(state.totalIncome),
                        icon = Icons.Outlined.AutoGraph,
                        gradient = AppGradients.accent,
                    )
                }

                state.bestSeller?.let { best ->
                    StatCard(
                        title = best.title,
                        value = best.value,
                        supporting = best.supporting,
                        icon = Icons.Outlined.Star,
                        gradient = AppGradients.accentWarm,
                    )
                }

                state.topRevenueProduct?.let { top ->
                    StatCard(
                        title = top.title,
                        value = top.value,
                        supporting = top.supporting,
                        icon = Icons.Outlined.AutoGraph,
                        gradient = AppGradients.accent,
                    )
                }

                if (state.insights.isNotEmpty()) {
                    androidx.compose.material3.Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(22.dp),
                        colors = androidx.compose.material3.CardDefaults.cardColors(containerColor = com.hastakala.shop.ui.theme.Surface1),
                        elevation = androidx.compose.material3.CardDefaults.cardElevation(defaultElevation = 10.dp),
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Smart Insights", style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(10.dp))
                            state.insights.forEach { insight ->
                                Text("• $insight", style = MaterialTheme.typography.bodyMedium)
                                Spacer(Modifier.height(4.dp))
                            }
                        }
                    }
                }

                if (state.suggestions.isNotEmpty()) {
                    androidx.compose.material3.Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(22.dp),
                        colors = androidx.compose.material3.CardDefaults.cardColors(containerColor = com.hastakala.shop.ui.theme.Surface1),
                        elevation = androidx.compose.material3.CardDefaults.cardElevation(defaultElevation = 10.dp),
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Inventory Suggestions", style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(10.dp))
                            state.suggestions.forEach { suggestion ->
                                Text("• $suggestion", style = MaterialTheme.typography.bodyMedium)
                                Spacer(Modifier.height(4.dp))
                            }
                        }
                    }
                }

                PieChartCard(
                    title = "Color Distribution",
                    items = state.colorCounts,
                    colors = listOf(AccentPurple, AccentBlue, AccentOrange, AccentPink, Color(0xFF34D399), Color(0xFFF1F3FF)),
                )

                BarChartCard(
                    title = "Product Sales",
                    items = state.productCounts,
                    colors = listOf(AccentBlue, AccentPurple, AccentPink, AccentOrange, Color(0xFF34D399), Color(0xFFF1F3FF)),
                )
            }
        }
    }
}

