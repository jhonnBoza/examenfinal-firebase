package edu.pe.tecsup.productmanager.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import edu.pe.tecsup.productmanager.data.repository.AuthRepository
import edu.pe.tecsup.productmanager.data.repository.ProductRepository

class ProductViewModelFactory : ViewModelProvider.Factory {
    private val productRepository = ProductRepository()
    private val authRepository = AuthRepository()

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductViewModel::class.java)) {
            return ProductViewModel(productRepository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

