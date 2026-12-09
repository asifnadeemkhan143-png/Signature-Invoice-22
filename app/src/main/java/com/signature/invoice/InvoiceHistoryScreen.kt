package com.signature.invoice

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InvoiceHistoryScreen(viewModel: InvoiceViewModel) {

    val invoices by viewModel.invoices.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Invoice History",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (invoices.isEmpty()) {
            Text("No invoices saved yet.")
        } else {
            LazyColumn {
                items(invoices) { invoice ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text("Invoice: ${invoice.invoiceNumber}")
                            Text("Shop: ${invoice.shopName}")
                            Text("Date: ${invoice.invoiceDate}")
                            Text("Total: Rs. ${invoice.grandTotal}")

                            TextButton(
                                onClick = {
                                    viewModel.deleteInvoice(invoice)
                                }
                            ) {
                                Text("Delete Invoice")
                            }
                        }
                    }
                }
            }
        }
    }
}
