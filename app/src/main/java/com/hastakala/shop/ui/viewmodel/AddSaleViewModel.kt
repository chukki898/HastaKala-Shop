package com.hastakala.shop.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hastakala.shop.data.SalesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AddSaleUiState(
    val selectedProduct: String? = null,
    val selectedColor: String? = null,
    val priceInput: String = "",
    val isSaving: Boolean = false,
    val showSavedToast: Boolean = false,
)

class AddSaleViewModel(
    private val repository: SalesRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(AddSaleUiState())
    val uiState: StateFlow<AddSaleUiState> = _uiState.asStateFlow()

    fun selectProduct(product: String) {
        _uiState.update { it.copy(selectedProduct = product, showSavedToast = false) }
    }

    fun selectColor(color: String) {
        _uiState.update { it.copy(selectedColor = color, showSavedToast = false) }
    }

    fun updatePrice(price: String) {
        _uiState.update { it.copy(priceInput = price, showSavedToast = false) }
    }

    fun saveSale(nowMillis: Long) {
        val product = _uiState.value.selectedProduct ?: return
        val color = _uiState.value.selectedColor ?: return
        val price = _uiState.value.priceInput.toDoubleOrNull() ?: return

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, showSavedToast = false) }
            repository.addSale(productName = product, color = color, price = price, timestamp = nowMillis)
            _uiState.update { 
                it.copy(
                    isSaving = false, 
                    showSavedToast = true,
                    selectedProduct = null,
                    selectedColor = null,
                    priceInput = ""
                ) 
            }
        }
    }

    fun consumeSavedToast() {
        _uiState.update { it.copy(showSavedToast = false) }
    }
}

