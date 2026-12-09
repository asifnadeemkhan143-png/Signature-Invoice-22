package com.signature.invoice

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@Composable
fun ShopSettingsScreen() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val database = remember {
        InvoiceDatabase.getDatabase(context)
    }
    val scope = rememberCoroutineScope()

    var shopName by remember { mutableStateOf("") }
    var ownerName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    val shops by database.shopDao().getAllShops()
        .collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Shop Management", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = shopName,
            onValueChange = { shopName = it },
            label = { Text("Shop Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = ownerName,
            onValueChange = { ownerName = it },
            label = { Text("Owner Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Address") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (shopName.isNotBlank()) {
                    scope.launch {
                        database.shopDao().insertShop(
                            ShopEntity(
                                shopName = shopName,
                                ownerName = ownerName,
                                phone = phone,
                                address = address
                            )
                        )
                        shopName = ""
                        ownerName = ""
                        phone = ""
                        address = ""
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Shop")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Saved Shops", style = MaterialTheme.typography.titleMedium)

        LazyColumn {
            items(shops) { shop ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(shop.shopName)
                        Text(shop.ownerName)
                        Text(shop.phone)
                        Text(shop.address)
                    }
                }
            }
        }
    }
}
