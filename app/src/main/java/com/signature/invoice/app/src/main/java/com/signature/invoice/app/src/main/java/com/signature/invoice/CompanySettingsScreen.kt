package com.signature.invoice

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CompanySettingsScreen(
    viewModel: InvoiceViewModel
) {
    val company by viewModel.company.collectAsState()

    var companyName by remember(company) {
        mutableStateOf(company?.companyName ?: "")
    }
    var address by remember(company) {
        mutableStateOf(company?.address ?: "")
    }
    var phone by remember(company) {
        mutableStateOf(company?.phone ?: "")
    }
    var ntn by remember(company) {
        mutableStateOf(company?.ntn ?: "")
    }
    var footer by remember(company) {
        mutableStateOf(company?.invoiceFooter ?: "")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Company Settings",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = companyName,
            onValueChange = { companyName = it },
            label = { Text("Company Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Address") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = ntn,
            onValueChange = { ntn = it },
            label = { Text("NTN (Optional)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = footer,
            onValueChange = { footer = it },
            label = { Text("Invoice Footer") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                viewModel.saveCompany(
                    CompanyEntity(
                        companyName = companyName,
                        address = address,
                        phone = phone,
                        ntn = ntn,
                        invoiceFooter = footer
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Company Details")
        }
    }
}
