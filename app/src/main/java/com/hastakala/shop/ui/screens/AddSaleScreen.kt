package com.hastakala.shop.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hastakala.shop.di.AppGraph
import com.hastakala.shop.ui.components.ColorChip
import com.hastakala.shop.ui.components.GradientButton
import com.hastakala.shop.ui.components.ScreenEnter
import com.hastakala.shop.ui.theme.Surface1
import com.hastakala.shop.ui.components.SelectableProductCard
import com.hastakala.shop.ui.model.Catalog
import com.hastakala.shop.ui.theme.AppGradients
import com.hastakala.shop.ui.viewmodel.AddSaleViewModel
import com.hastakala.shop.ui.viewmodel.AddSaleViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSaleScreen(onBack: () -> Unit) {
    val snackbarHostState = remember { SnackbarHostState() }

    val vm: AddSaleViewModel = viewModel(
        factory = AddSaleViewModelFactory(AppGraph.salesRepository(androidx.compose.ui.platform.LocalContext.current)),
    )
    val state by vm.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.showSavedToast) {
        if (state.showSavedToast) {
            snackbarHostState.showSnackbar("Sale saved")
            vm.consumeSavedToast()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Sale") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Outlined.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = androidx.compose.ui.graphics.Color.Transparent,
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
                Text("Pick a product", style = MaterialTheme.typography.titleLarge)

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.height(260.dp),
                ) {
                    items(Catalog.products) { product ->
                        SelectableProductCard(
                            name = product.name,
                            icon = product.icon,
                            selected = state.selectedProduct == product.name,
                            onClick = { vm.selectProduct(product.name) },
                        )
                    }
                }

                Text("Choose a color", style = MaterialTheme.typography.titleLarge)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Catalog.colorOptions.forEach { (name, color) ->
                        ColorChip(
                            color = color,
                            selected = state.selectedColor == name,
                            onClick = { vm.selectColor(name) },
                            modifier = Modifier.size(44.dp),
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = state.priceInput,
                    onValueChange = vm::updatePrice,
                    label = { Text("Price (₹)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Surface1,
                        unfocusedContainerColor = Surface1,
                    )
                )

                Spacer(Modifier.height(6.dp))

                val isPriceValid = state.priceInput.isNotBlank() && state.priceInput.toDoubleOrNull() != null
                val canSave = state.selectedProduct != null && state.selectedColor != null && isPriceValid && !state.isSaving
                GradientButton(
                    text = "Save Sale",
                    gradient = AppGradients.accent,
                    enabled = canSave,
                    loading = state.isSaving,
                    leadingIcon = Icons.Outlined.Save,
                    onClick = { vm.saveSale(System.currentTimeMillis()) },
                )

                AnimatedVisibility(visible = !canSave) {
                    Text(
                        "Select a product, color, and valid price to save.",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
    }
}

