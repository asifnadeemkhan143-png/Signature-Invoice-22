
package com.signature.invoice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {

    private val viewModel: InvoiceViewModel by viewModels {
        InvoiceViewModelFactory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                SignatureInvoiceApp(viewModel)
            }
        }
    }
}

private data class InvoiceRow(
    val productName: String = "",
    val quantity: String = "1",
    val rate: String = "0"
) {
    val amount: Double
        get() = (quantity.toDoubleOrNull() ?: 0.0) *
                (rate.toDoubleOrNull() ?: 0.0)
}

@Composable
fun SignatureInvoiceApp(viewModel: InvoiceViewModel) {

    var selectedScreen by remember { mutableStateOf("Invoice") }

    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            "SIGNATURE INVOICE",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            listOf(
                "Invoice",
                "History",
                "Shops",
                "Products",
                "Company"
            ).forEach { screen ->
                TextButton(
                    onClick = { selectedScreen = screen },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        screen,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }

        HorizontalDivider()

        when (selectedScreen) {
            "Invoice" -> NewInvoiceScreen(viewModel)
            "History" -> InvoiceHistoryScreen(viewModel)
            "Shops" -> ShopSettingsScreen(viewModel)
            "Products" -> ProductSettingsScreen(viewModel)
            "Company" -> CompanySettingsScreen(viewModel)
        }
    }
}

@Composable
fun NewInvoiceScreen(viewModel: InvoiceViewModel) {

    val products by viewModel.products.collectAsState()
    val shops by viewModel.shops.collectAsState()
    val company by viewModel.company.collectAsState()

    var shopName by remember { mutableStateOf("") }
    var percentage by remember { mutableStateOf("0") }
    var rows by remember {
        mutableStateOf(listOf(InvoiceRow()))
    }

    var shopExpanded by remember { mutableStateOf(false) }
    var savedMessage by remember { mutableStateOf("") }

    val productTotal = rows.sumOf { it.amount }
    val percent = percentage.toDoubleOrNull() ?: 0.0
    val percentAmount = productTotal * percent / 100.0
    val grandTotal = productTotal - percentAmount

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            company?.companyName?.takeIf { it.isNotBlank() }
                ?: "Signature Invoice",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            "Invoice Date: " +
                SimpleDateFormat(
                    "dd-MM-yyyy",
                    Locale.getDefault()
                ).format(Date())
        )

        Spacer(Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = shopExpanded,
            onExpandedChange = { shopExpanded = !shopExpanded }
        ) {
            OutlinedTextField(
                value = shopName,
                onValueChange = { shopName = it },
                label = { Text("Shop Name") },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(shopExpanded)
                }
            )

            ExposedDropdownMenu(
                expanded = shopExpanded,
                onDismissRequest = { shopExpanded = false }
            ) {
                shops.forEach { shop ->
                    DropdownMenuItem(
                        text = { Text(shop.shopName) },
                        onClick = {
                            shopName = shop.shopName
                            shopExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            "Invoice Products",
            style = MaterialTheme.typography.titleMedium
        )

        rows.forEachIndexed { index, row ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Column(Modifier.padding(12.dp)) {

                    var expanded by remember { mutableStateOf(false) }

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            value = row.productName,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Product") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor()
                        )

                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            products.forEach { product ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            "${product.name} - Rs. ${product.defaultRate}"
                                        )
                                    },
                                    onClick = {
                                        rows = rows.toMutableList().also {
                                            it[index] = row.copy(
                                                productName = product.name,
                                                rate = product.defaultRate.toString()
                                            )
                                        }
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = row.quantity,
                        onValueChange = { value ->
                            rows = rows.toMutableList().also {
                                it[index] = row.copy(quantity = value)
                            }
                        },
                        label = { Text("Quantity") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = row.rate,
                        onValueChange = { value ->
                            rows = rows.toMutableList().also {
                                it[index] = row.copy(rate = value)
                            }
                        },
                        label = { Text("Rate (PKR)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text("Amount: Rs. ${"%.2f".format(row.amount)}")

                    TextButton(
                        onClick = {
                            if (rows.size > 1) {
                                rows = rows.filterIndexed { i, _ -> i != index }
                            }
                        }
                    ) {
                        Text("Delete Row")
                    }
                }
            }
        }

        OutlinedButton(
            onClick = {
                rows = rows + InvoiceRow(
                    productName = "",
                    quantity = "1",
                    rate = "0"
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("+ Add Product")
        }

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = percentage,
            onValueChange = { percentage = it },
            label = { Text("Discount Percentage (%)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Text("Products Total: Rs. %.2f".format(productTotal))
        Text("Discount: Rs. %.2f".format(percentAmount))

        Text(
            "Grand Total: Rs. %.2f".format(grandTotal),
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                if (shopName.isNotBlank() &&
                    rows.isNotEmpty() &&
                    rows.all {
                        it.productName.isNotBlank() &&
                        (it.quantity.toDoubleOrNull() ?: 0.0) > 0 &&
                        (it.rate.toDoubleOrNull() ?: -1.0) >= 0
                    } &&
                    percent >= 0
                ) {
                    val invoiceNumber = "INV-" +
                        SimpleDateFormat(
                            "yyyyMMdd-HHmmss",
                            Locale.getDefault()
                        ).format(Date())

                    val date = SimpleDateFormat(
                        "dd-MM-yyyy",
                        Locale.getDefault()
                    ).format(Date())

                    val invoice = InvoiceEntity(
                        invoiceNumber = invoiceNumber,
                        shopName = shopName.trim(),
                        invoiceDate = date,
                        productsTotal = productTotal,
                        percentage = percent,
                        percentageAmount = percentAmount,
                        grandTotal = grandTotal
                    )

                    val invoiceItems = rows.map {
                        InvoiceItemEntity(
                            invoiceId = 0,
                            productName = it.productName,
                            quantity = it.quantity.toDouble(),
                            rate = it.rate.toDouble(),
                            amount = it.amount
                        )
                    }

                    viewModel.saveInvoice(invoice, invoiceItems)

                    savedMessage = "Invoice saved: $invoiceNumber"

                    shopName = ""
                    percentage = "0"
                    rows = listOf(InvoiceRow())
                } else {
                    savedMessage =
                        "Please enter shop name and valid products."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Invoice")
        }

        if (savedMessage.isNotBlank()) {
            Text(
                savedMessage,
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        Spacer(Modifier.height(24.dp))
    }
}
