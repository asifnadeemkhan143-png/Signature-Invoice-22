
package com.signature.invoice

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch

@Composable
fun ProductSettingsScreen() {
    val context = LocalContext.current
    val database = remember {
        InvoiceDatabase.getDatabase(context)
    }
    val scope = rememberCoroutineScope()

    var name by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf("") }

    val products by database.productDao()
        .getAll()
        .collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Product Management",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Product Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = rate,
            onValueChange = { rate = it },
            label = { Text("Default Rate") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val price = rate.toDoubleOrNull()
                if (name.isNotBlank() && price != null && price >= 0) {
                    scope.launch {
                        database.productDao().insert(
                            ProductEntity(
                                name = name,
                                defaultRate = price
                            )
                        )
                        name = ""
                        rate = ""
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Product")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Saved Products")

        LazyColumn {
            items(products) { product ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(product.name)
                        Text("Rs. ${product.defaultRate}")
                    }
                }
            }
        }
    }
}
