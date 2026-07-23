package com.example.assignment_3.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.assignment_3.model.HistoryItem
import com.example.assignment_3.model.Product
import java.util.Date

class CashRegisterViewModel : ViewModel() {
    val products = mutableStateListOf(
        Product("Pants", 10, 20.44),
        Product("Shoes", 100, 10.44),
        Product("Hats", 30, 5.9)
    )

    val history = mutableStateListOf<HistoryItem>()

    val selectedProduct = mutableStateOf<Product?>(null)
    val selectedQuantityString = mutableStateOf("")
    val lastPurchaseMessage = mutableStateOf<String?>(null)

    val totalPrice: Double
        get() {
            val product = selectedProduct.value ?: return 0.0
            val qty = selectedQuantityString.value.toIntOrNull() ?: return 0.0
            return product.price * qty
        }

    fun selectProduct(product: Product) {
        selectedProduct.value = product
    }

    fun appendQuantity(digit: String) {
        selectedQuantityString.value += digit
    }

    fun clearQuantity() {
        selectedQuantityString.value = ""
    }

    fun buy(): String? {
        val product = selectedProduct.value
        val qty = selectedQuantityString.value.toIntOrNull()

        if (product == null || qty == null || qty <= 0) {
            return "All fields are required!"
        }

        if (qty > product.quantity) {
            return "No enough quantity in the stock!"
        }

        val purchaseTotal = totalPrice
        
        val index = products.indexOf(product)
        if (index != -1) {
            val updatedProduct = product.copy(quantity = product.quantity - qty)
            products[index] = updatedProduct
            selectedProduct.value = updatedProduct
        }

        history.add(
            HistoryItem(
                name = product.name,
                quantity = qty,
                totalPrice = purchaseTotal,
                purchaseDate = Date()
            )
        )

        lastPurchaseMessage.value = "Your purchase is $qty ${product.name} for $purchaseTotal"

        clearQuantity()
        selectedProduct.value = null
        
        return null
    }

    fun clearPurchaseMessage() {
        lastPurchaseMessage.value = null
    }
    
    fun restock(product: Product, newQuantity: Int): Boolean {
        val index = products.indexOf(product)
        if (index != -1 && newQuantity > 0) {
            products[index] = product.copy(quantity = product.quantity + newQuantity)
            return true
        }
        return false
    }
}
