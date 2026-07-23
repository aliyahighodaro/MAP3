package com.example.assignment_3.ui.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assignment_3.model.Product
import com.example.assignment_3.viewmodel.CashRegisterViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: CashRegisterViewModel, onManagerClick: () -> Unit) {
    val context = LocalContext.current
    
    if (viewModel.lastPurchaseMessage.value != null) {
        AlertDialog(
            onDismissRequest = { viewModel.clearPurchaseMessage() },
            title = { Text("Thank You for your purchase") },
            text = { Text(viewModel.lastPurchaseMessage.value!!) },
            confirmButton = {
                TextButton(onClick = { viewModel.clearPurchaseMessage() }) {
                    Text("OK")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cash Register App", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF00BCD4)),
                actions = {
                    Button(
                        onClick = onManagerClick,
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00BCD4))
                    ) {
                        Text("MANAGER", color = Color.White)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = viewModel.selectedProduct.value?.name ?: "Product Type",
                fontSize = 20.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                 Text(text = "Total", modifier = Modifier.padding(end = 16.dp))
            }

            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                Column(modifier = Modifier.weight(3f)) {
                    val digits = listOf(
                        listOf("1", "2", "3"),
                        listOf("4", "5", "6"),
                        listOf("7", "8", "9"),
                        listOf("C", "0")
                    )
                    
                    digits.forEach { row ->
                        Row(modifier = Modifier.fillMaxWidth()) {
                            row.forEach { digit ->
                                Button(
                                    onClick = {
                                        if (digit == "C") viewModel.clearQuantity()
                                        else viewModel.appendQuantity(digit)
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(2.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00BCD4)),
                                    shape = MaterialTheme.shapes.small
                                ) {
                                    Text(digit, color = Color.Black)
                                }
                            }
                            if (row.size < 3) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier.weight(1f).padding(start = 8.dp).fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Total", fontSize = 12.sp, color = Color.Black)
                    Text(
                        text = String.format(Locale.getDefault(), "%.2f", viewModel.totalPrice),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Button(
                        onClick = {
                            val error = viewModel.buy()
                            if (error != null) {
                                Toast.makeText(context, error, Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00BCD4)),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text("BUY", color = Color.Black)
                    }
                }
            }

            Text(
                text = viewModel.selectedQuantityString.value.ifEmpty { "Quantity" },
                modifier = Modifier.padding(vertical = 8.dp),
                fontSize = 18.sp,
                color = Color.Black
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                items(viewModel.products) { product ->
                    ProductItemRow(product = product) {
                        viewModel.selectProduct(product)
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
fun ProductItemRow(product: Product, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = product.name, fontWeight = FontWeight.Bold, color = Color.Black)
            Text(text = String.format(Locale.getDefault(), "%.2f", product.price), color = Color.Gray)
        }
        Text(text = product.quantity.toString(), color = Color.Black)
    }
}
