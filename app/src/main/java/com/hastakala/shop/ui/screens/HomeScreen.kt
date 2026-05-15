package com.hastakala.shop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.AddShoppingCart
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hastakala.shop.ui.components.GradientActionCard
import com.hastakala.shop.ui.components.ScreenEnter
import com.hastakala.shop.ui.theme.AppGradients

@Composable
fun HomeScreen(
    onAddSale: () -> Unit,
    onAnalytics: () -> Unit,
    onIncome: () -> Unit,
) {
    ScreenEnter {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppGradients.hero)
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Text("HastaKala Shop", style = MaterialTheme.typography.headlineLarge)
            Text(
                "Micro Sales Analytics for artisans — track sales, spot best sellers, and grow smarter.",
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(Modifier.height(10.dp))

            GradientActionCard(
                title = "Add Sale",
                subtitle = "Quickly record a product + color",
                icon = Icons.Outlined.AddShoppingCart,
                gradient = AppGradients.accent,
                onClick = onAddSale,
            )
            GradientActionCard(
                title = "View Analytics",
                subtitle = "Best-sellers, color distribution, trends",
                icon = Icons.Outlined.Analytics,
                gradient = AppGradients.accentWarm,
                onClick = onAnalytics,
            )
            GradientActionCard(
                title = "Income Summary",
                subtitle = "Today, this week, and this month",
                icon = Icons.Outlined.Payments,
                gradient = AppGradients.accent,
                onClick = onIncome,
            )

            Spacer(Modifier.height(8.dp))
            Text(
                "Tip: Add a few sales to see charts animate.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(PaddingValues(top = 4.dp)),
            )
        }
    }
}

