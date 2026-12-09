
package com.signature.invoice

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProductSettingsScreen(
    viewModel: InvoiceViewModel
) {
    val products by viewModel.products.collectAsState()

    var name by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf("") }
    var editingProduct by remember {
        mutableStateOf<ProductEntity?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Product Management",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Product Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = rate,
            onValueChange = { rate = it },
            label = { Text("Default Rate (PKR)") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val price = rate.toDoubleOrNull()

                if (name.isNotBlank() && price != null && price >= 0) {
                    val product = editingProduct

                    if (product == null) {
                        viewModel.saveProduct(
                            ProductEntity(
                                name = name.trim(),
                                defaultRate = price
                            )
                        )
                    } else {
                        viewModel.updateProduct(
                            product.copy(
                                name = name.trim(),
                                defaultRate = price
                            )
                        )
                    }

                    name = ""
                    rate = ""
                    editingProduct = null
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (editingProduct == null) "Save Product"
                else "Update Product"
            )
        }

        Spacer(Modifier.height(16.dp))

        Text("Saved Products")

        LazyColumn {
            items(products, key = { it.id }) { product ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(product.name)
                        Text("Rs. ${product.defaultRate}")

                        Row {
                            TextButton(
                                onClick = {
                                    editingProduct = product
                                    name = product.name
                                    rate = product.defaultRate.toString()
                                }
                            ) {
                                Text("Edit")
                            }

                            TextButton(
                                onClick = {
                                    viewModel.deleteProduct(product)

                                    if (editingProduct?.id == product.id) {
                                        editingProduct = null
                                        name = ""
                                        rate = ""
                                    }
                                }
                            ) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}
