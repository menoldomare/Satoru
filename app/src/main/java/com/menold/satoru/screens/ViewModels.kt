package com.example.trailora

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class HomeUiState(
    val selectedCategory: String = "All",
    val cartCount: Int = 2
)

class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun selectCategory(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun addToCart() {
        _uiState.update { it.copy(cartCount = it.cartCount + 1) }
    }
}

data class ProductUiState(
    val selectedColor: Int = 2,
    val selectedSize: String = "20L",
    val selectedImage: Int = 0,
    val cartCount: Int = 0
)

class ProductViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProductUiState())
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    fun selectColor(index: Int) = _uiState.update { it.copy(selectedColor = index) }
    fun selectSize(size: String) = _uiState.update { it.copy(selectedSize = size) }
    fun selectImage(index: Int) = _uiState.update { it.copy(selectedImage = index) }
    fun addToCart() = _uiState.update { it.copy(cartCount = it.cartCount + 1) }
}
