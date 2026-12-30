package com.group.auto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GroupApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupApp() {
    val cars = remember {
        mutableStateListOf("Toyota Corolla", "Toyota Camry", "Toyota Land Cruiser", "Toyota Hilux", "Toyota RAV4")
    }
    var search by remember { mutableStateOf("") }
    var showAddDialog by remember { mutableStateOf(false) }
    var newCar by remember { mutableStateOf("") }
    val filteredCars = cars.filter { it.contains(search.trim(), ignoreCase = true) }

    MaterialTheme {
        Scaffold(topBar = {
            TopAppBar(title = { Text("GROUP  |  خودروهای تویوتا", fontWeight = FontWeight.Bold) })
        }) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(20.dp)) {
                Text("خرید و فروش خودروهای تویوتا", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("خودروی موردنظرت را جست‌وجو کن یا آگهی تازه‌ای اضافه کن.")
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("جست‌وجوی مدل خودرو") },
                    singleLine = true
                )
                Spacer(Modifier.height(12.dp))
                Button(onClick = { showAddDialog = true }, modifier = Modifier.fillMaxWidth()) {
                    Text("＋ ثبت آگهی خودرو")
                }
                Spacer(Modifier.height(20.dp))
                Text("آگهی‌های خودرو (${filteredCars.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(10.dp))
                if (filteredCars.isEmpty()) {
                    Text("خودرویی با این نام پیدا نشد.")
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(filteredCars) { car ->
                            Card(Modifier.fillMaxWidth()) {
                                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text(car, modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
                                    Text("تویوتا")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("ثبت آگهی آزمایشی") },
            text = {
                OutlinedTextField(value = newCar, onValueChange = { newCar = it }, label = { Text("مدل خودرو") }, singleLine = true)
            },
            confirmButton = {
                TextButton(onClick = {
                    val name = newCar.trim()
                    if (name.isNotEmpty()) {
                        cars.add("Toyota $name")
                        newCar = ""
                        showAddDialog = false
                    }
                }) { Text("افزودن") }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) { Text("انصراف") }
            }
        )
    }
}
