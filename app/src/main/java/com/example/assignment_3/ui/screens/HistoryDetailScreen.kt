package com.example.assignment_3.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assignment_3.viewmodel.CashRegisterViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryDetailScreen(
    index: Int,
    viewModel: CashRegisterViewModel,
    onBackClick: () -> Unit
) {
    val item = viewModel.history.getOrNull(index)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Purchase Details", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF00BCD4))
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (item != null) {
                Text(text = "Product: ${item.name}", fontSize = 20.sp)
                Text(text = "Price: ${String.format(Locale.getDefault(), "%.2f", item.totalPrice)}", fontSize = 20.sp)
                Text(text = "Purchase Date: ${item.purchaseDate}", fontSize = 16.sp, modifier = Modifier.padding(top = 8.dp))
            } else {
                Text(text = "Error: Item not found")
            }
        }
    }
}
