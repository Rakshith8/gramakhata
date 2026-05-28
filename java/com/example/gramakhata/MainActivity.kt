package com.example.gramakhata

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                GramaKhataApp()
            }
        }
    }
}

@Composable
fun GramaKhataApp() {

    var customerName by remember { mutableStateOf("") }
    val customers = remember { mutableStateListOf<String>() }

    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text("GramaKhata")
            })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            OutlinedTextField(
                value = customerName,
                onValueChange = {
                    customerName = it
                },
                label = {
                    Text("Customer Name")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    if (customerName.isNotEmpty()) {
                        customers.add(customerName)
                        customerName = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Customer")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Customer List",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn {
                items(customers) { customer ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        Text(
                            text = customer,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}