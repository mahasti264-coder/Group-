package com.group.auto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class CarAd(val id: Int, val model: String, val year: String, val price: String, val city: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GroupApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupApp() {
    val navy = Color(0xFF14243A)
    val blue = Color(0xFF315C91)
    val cars = remember {
        mutableStateListOf(
            CarAd(1, "Land Cruiser", "نمونه · ۲۰۲۲", "برای قیمت تماس بگیرید", "تهران"),
            CarAd(2, "Hilux", "نمونه · ۲۰۲۱", "برای قیمت تماس بگیرید", "تبریز"),
            CarAd(3, "Corolla", "نمونه · ۲۰۲۳", "برای قیمت تماس بگیرید", "شیراز"),
            CarAd(4, "RAV4", "نمونه · ۲۰۲۰", "برای قیمت تماس بگیرید", "اصفهان")
        )
    }
    val favorites = remember { mutableStateListOf<Int>() }
    var search by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf("همه") }
    var showAdd by remember { mutableStateOf(false) }
    var model by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }

    val shown = cars.filter {
        (it.model.contains(search, true) || it.city.contains(search, true)) &&
        (selectedTab != "علاقه‌مندی‌ها" || favorites.contains(it.id))
    }

    MaterialTheme(colorScheme = lightColorScheme(primary = blue, background = Color(0xFFF5F7FA))) {
        Scaffold(
            containerColor = Color(0xFFF5F7FA),
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("GROUP", color = navy, fontWeight = FontWeight.ExtraBold)
                            Text("بازار خرید و فروش تویوتا", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                        }
                    },
                    actions = { Text("نسخه آزمایشی", modifier = Modifier.padding(end = 16.dp), color = blue, style = MaterialTheme.typography.labelMedium) }
                )
            },
            floatingActionButton = {
                ExtendedFloatingActionButton(
                    onClick = { showAdd = true },
                    containerColor = blue,
                    contentColor = Color.White,
                    content = { Text("ثبت آگهی") }
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = selectedTab == "همه",
                        onClick = { selectedTab = "همه" },
                        icon = { Text("⌂") }, label = { Text("آگهی‌ها") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == "علاقه‌مندی‌ها",
                        onClick = { selectedTab = "علاقه‌مندی‌ها" },
                        icon = { Icon(Icons.Default.Favorite, null) }, label = { Text("ذخیره‌شده") }
                    )
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = navy),
                        shape = RoundedCornerShape(22.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Text("تویوتای موردنظرت را پیدا کن", color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(6.dp))
                            Text("آگهی‌های خرید و فروش خودروهای تویوتا", color = Color(0xFFD8E3F1))
                            Spacer(Modifier.height(16.dp))
                            OutlinedTextField(
                                value = search,
                                onValueChange = { search = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("جست‌وجوی مدل یا شهر") },
                                leadingIcon = { Icon(Icons.Default.Search, null) },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = Color.White,
                                    unfocusedContainerColor = Color.White,
                                    focusedBorderColor = Color.White,
                                    unfocusedBorderColor = Color.White
                                )
                            )
                        }
                    }
                }
                item {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Text(if (selectedTab == "همه") "آگهی‌های خودرو" else "علاقه‌مندی‌ها", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        Text("${shown.size} مورد", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                    }
                }
                if (shown.isEmpty()) {
                    item { Text("موردی پیدا نشد.", modifier = Modifier.padding(20.dp), color = Color.Gray) }
                } else {
                    items(shown, key = { it.id }) { car ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    Modifier.size(76.dp).background(Color(0xFFEAF0F7), RoundedCornerShape(14.dp)),
                                    contentAlignment = Alignment.Center
                                ) { Text("TOYOTA", color = blue, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.labelMedium) }
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(car.model, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, color = navy)
                                    Text(car.year, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                                    Spacer(Modifier.height(5.dp))
                                    Text(car.price, color = blue, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodySmall)
                                    Text(car.city, color = Color.Gray, style = MaterialTheme.typography.labelSmall)
                                }
                                IconButton(onClick = {
                                    if (favorites.contains(car.id)) favorites.remove(car.id) else favorites.add(car.id)
                                }) {
                                    Icon(
                                        if (favorites.contains(car.id)) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                        contentDescription = "علاقه‌مندی",
                                        tint = if (favorites.contains(car.id)) Color(0xFFD64C62) else Color.Gray
                                    )
                                }
                            }
                        }
                    }
                }
                item {
                    Text(
                        "توجه: موارد بالا آگهی نمونه هستند. برای انتشار آگهی واقعی، ثبت‌نام و سرور امن باید تکمیل شود.",
                        color = Color.Gray,
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
            }
        }
    }

    if (showAdd) {
        AlertDialog(
            onDismissRequest = { showAdd = false },
            title = { Text("ثبت آگهی آزمایشی") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(model, { model = it }, label = { Text("مدل تویوتا") }, singleLine = true)
                    OutlinedTextField(year, { year = it }, label = { Text("سال ساخت") }, singleLine = true)
                    OutlinedTextField(price, { price = it }, label = { Text("قیمت") }, singleLine = true)
                    OutlinedTextField(city, { city = it }, label = { Text("شهر") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (model.isNotBlank()) {
                        cars.add(0, CarAd((cars.maxOfOrNull { it.id } ?: 0) + 1, model.trim(), year.trim().ifBlank { "نامشخص" }, price.trim().ifBlank { "توافقی" }, city.trim().ifBlank { "نامشخص" }))
                        model = ""; year = ""; price = ""; city = ""; showAdd = false
                        selectedTab = "همه"
                    }
                }) { Text("ثبت") }
            },
            dismissButton = { TextButton(onClick = { showAdd = false }) { Text("انصراف") } }
        )
    }
}
