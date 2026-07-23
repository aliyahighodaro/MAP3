package com.example.assignment_3.model

import java.util.Date

data class HistoryItem(
    val name: String,
    val quantity: Int,
    val totalPrice: Double,
    val purchaseDate: Date
)
