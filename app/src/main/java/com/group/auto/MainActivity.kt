package com.group.auto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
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

@Composable
fun GroupApp() {
    val cars = listOf("Toyota Corolla", "Toyota Camry", "Toyota Land Cruiser", "Toyota Hilux", "Toyota RAV4")
    MaterialTheme {
        Scaffold(topBar = { TopAppBar(title = { Text("GROUP  |  خودروهای تویوتا", fontWeight = FontWeight.Bold) }) }) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(20.dp)) {
                Text("خرید و فروش مطمئن خودروهای تویوتا", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("آگهی‌های خودرو را ببینید یا آگهی خود را ثبت کنید.")
                Spacer(Modifier.height(20.dp))
                Button(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("ثبت آگهی خودرو") }
                Spacer(Modifier.height(20.dp))
                Text("دسته‌بندی خودروها", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(cars) { car -> Card(Modifier.fillMaxWidth()) { Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) { Text(car, modifier = Modifier.weight(1f)); Text("مشاهده") } } }
                }
            }
        }
    }
}
