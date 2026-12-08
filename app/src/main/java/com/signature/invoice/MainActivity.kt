
package com.signature.invoice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Navy = Color(0xFF101D35)
private val Gold = Color(0xFFD6AD55)

data class InvoiceItem(
    val name: String,
    val qty: String,
    val rate: String
) {
    val amount: Double
        get() = (qty.toDoubleOrNull() ?: 0.0) *
                (rate.toDoubleOrNull() ?: 0.0)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                SignatureInvoiceApp()
            }
        }
    }
}

@Composable
fun SignatureInvoiceApp() {
    var shop by remember { mutableStateOf("") }
    var percentage by remember { mutableStateOf("0") }
    var invoiceNumber by remember { mutableIntStateOf(1) }

    val products = listOf(
        "Lipton 900g" to 1845,
        "Lipton 430g" to 970,
        "Lipton 170g" to 395,
        "Lipton 85g" to 200,
        "Lipton Tea Bags 100s" to 1145,
        "Lipton Tea Bags 50s" to 545,
        "Lipton Tea Bags 25s" to 275,
        "Green Tea 25s" to 230,
        "Supreme 900g" to 1750,
        "Supreme 430g" to 896,
        "Supreme 170g" to 375,
        "Supreme 85g" to 190,
        "Lipton Jar 475g" to 1350
    )

    var rows by remember {
        mutableStateOf(
            listOf(InvoiceItem("Lipton 900g", "1", "1845"))
        )
    }

    val productTotal = rows.sumOf { it.amount }
    val percentAmount = productTotal *
            ((percentage.toDoubleOrNull() ?: 0.0) / 100.0)
    val grandTotal = productTotal - percentAmount

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6FA))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Navy)
                .padding(20.dp)
        ) {
            Text(
                "SIGNATURE INVOICE",
                color = Gold,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Offline Billing System",
                color = Color.White
            )
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    "Invoice #$invoiceNumber",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    SimpleDateFormat(
                        "dd-MM-yyyy",
                        Locale.getDefault()
                    ).format(Date())
                )
                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = shop,
                    onValueChange = { shop = it },
                    label = { Text("Shop Name") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            itemsIndexed(rows) { index, row ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(Modifier.padding(12.dp)) {
                        var expanded by remember { mutableStateOf(false) }

                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = !expanded }
                        ) {
                            OutlinedTextField(
                                value = row.name,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Product") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(
                                        expanded = expanded
                                    )
                                },
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth()
                            )

                            ExposedDropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }
                            ) {
                                products.forEach { product ->
                                    DropdownMenuItem(
                                        text = {
                                            Text("${product.first} - Rs. ${product.second}")
                                        },
                                        onClick = {
                                            rows = rows.toMutableList().also {
                                                it[index] = row.copy(
                                                    name = product.first,
                                                    rate = product.second.toString()
                                                )
                                            }
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = row.qty,
                                onValueChange = { value ->
                                    rows = rows.toMutableList().also {
                                        it[index] = row.copy(qty = value)
                                    }
                                },
                                label = { Text("Quantity") },
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Decimal
                                ),
                                modifier = Modifier.weight(1f)
                            )

                            OutlinedTextField(
                                value = row.rate,
                                onValueChange = { value ->
                                    rows = rows.toMutableList().also {
                                        it[index] = row.copy(rate = value)
                                    }
                                },
                                label = { Text("Rate") },
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Decimal
                                ),
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Text("Amount: Rs. ${"%.2f".format(row.amount)}")

                        Row {
                            TextButton(onClick = {
                                rows = rows + InvoiceItem(
                                    "Lipton 900g", "1", "1845"
                                )
                            }) {
                                Text("+ Add Row")
                            }

                            TextButton(onClick = {
                                if (rows.size > 1) {
                                    rows = rows.filterIndexed { i, _ ->
                                        i != index
                                    }
                                }
                            }) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = percentage,
                    onValueChange = { percentage = it },
                    label = { Text("Percentage (%)") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))

                Text("Products Total: Rs. %.2f".format(productTotal))
                Text("Percentage Amount: Rs. %.2f".format(percentAmount))
                Text(
                    "Grand Total: Rs. %.2f".format(grandTotal),
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )

                Button(
                    onClick = {
                        invoiceNumber++
                        shop = ""
                        percentage = "0"
                        rows = listOf(
                            InvoiceItem("Lipton 900g", "1", "1845")
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Navy
                    )
                ) {
                    Text("New Invoice")
                }
            }
        }
    }
}
