package com.group.admin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class AdminActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AdminApp() }
    }
}

@Composable
private fun AdminApp() {
    val navy = Color(0xFF14243A)
    val blue = Color(0xFF315C91)
    var preview by remember { mutableStateOf(false) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("") }

    MaterialTheme(colorScheme = lightColorScheme(primary = blue)) {
        if (!preview) {
            Column(
                modifier = Modifier.fillMaxSize().background(Color(0xFFF4F6FA)).padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("GROUP ADMIN", color = navy, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                Text("پنل مدیریت اختصاصی", color = Color.Gray)
                Spacer(Modifier.height(28.dp))
                OutlinedTextField(email, { email = it }, label = { Text("ایمیل مدیر") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(password, { password = it }, label = { Text("رمز عبور") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                Spacer(Modifier.height(16.dp))
                Button(onClick = { notice = "ورود واقعی تا اتصال سرویس احراز هویت امن فعال نمی‌شود." }, modifier = Modifier.fillMaxWidth()) {
                    Text("ورود مدیر")
                }
                TextButton(onClick = { preview = true }) { Text("مشاهده پیش‌نمایش پنل") }
                if (notice.isNotBlank()) Text(notice, color = Color(0xFF9A4B00))
                Spacer(Modifier.height(12.dp))
                Text("نسخه نمایشی؛ ورود و داده‌های واقعی هنوز به سرور متصل نیستند.", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize().background(Color(0xFFF4F6FA)).verticalScroll(rememberScrollState()).padding(20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("GROUP ADMIN", color = navy, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
                        Text("داشبورد مدیریت", color = Color.Gray)
                    }
                    TextButton(onClick = { preview = false }) { Text("خروج") }
                }
                Spacer(Modifier.height(18.dp))
                Card(colors = CardDefaults.cardColors(containerColor = navy), shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.padding(18.dp)) {
                        Text("خوش آمدید، مدیر", color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("نمای کلی سامانه GROUP", color = Color(0xFFD8E3F1))
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("آمار سامانه", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard("کاربران", "—", Modifier.weight(1f))
                    StatCard("آگهی‌ها", "—", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard("در انتظار بررسی", "—", Modifier.weight(1f))
                    StatCard("گزارش‌ها", "—", Modifier.weight(1f))
                }
                Spacer(Modifier.height(16.dp))
                Text("مدیریت", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                listOf("بررسی و تأیید آگهی‌ها", "مدیریت کاربران", "گزارش تخلف‌ها", "تنظیم کارمزدها", "گزارش مالی").forEach { title ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(title, modifier = Modifier.weight(1f), color = navy, fontWeight = FontWeight.SemiBold)
                            Text("در نسخه بعد", color = blue, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    "پیش‌نمایش رابط کاربری است. آمار و عملیات مدیریتی واقعی پس از راه‌اندازی سرور، پایگاه داده و احراز هویت نقش مدیر فعال می‌شوند.",
                    color = Color(0xFF8A4B08),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier.padding(vertical = 5.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Text(title, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            Text(value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        }
    }
}
