
package com.signature.invoice

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ShopSettingsScreen(
    viewModel: InvoiceViewModel
) {
    val shops by viewModel.shops.collectAsState()

    var shopName by remember { mutableStateOf("") }
    var ownerName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    var editingShop by remember {
        mutableStateOf<ShopEntity?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Shop Management",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(12.dp))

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
                    val oldShop = editingShop

                    if (oldShop == null) {
                        viewModel.saveShop(
                            ShopEntity(
                                shopName = shopName.trim(),
                                ownerName = ownerName,
                                phone = phone,
                                address = address
                            )
                        )
                    } else {
                        viewModel.updateShop(
                            oldShop.copy(
                                shopName = shopName.trim(),
                                ownerName = ownerName,
                                phone = phone,
                                address = address
                            )
                        )
                    }

                    shopName = ""
                    ownerName = ""
                    phone = ""
                    address = ""
                    editingShop = null
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (editingShop == null) "Save Shop"
                else "Update Shop"
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(
            "Saved Shops",
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn {
            items(shops, key = { it.id }) { shop ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(shop.shopName)
                        Text("Owner: ${shop.ownerName}")
                        Text("Phone: ${shop.phone}")
                        Text("Address: ${shop.address}")

                        Row {
                            TextButton(onClick = {
                                editingShop = shop
                                shopName = shop.shopName
                                ownerName = shop.ownerName
                                phone = shop.phone
                                address = shop.address
                            }) {
                                Text("Edit")
                            }

                            TextButton(onClick = {
                                viewModel.deleteShop(shop)
                            }) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}
