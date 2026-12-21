package com.globalchat.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.CircleShape
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF138653)
private val LightBackground = Color(0xFFF7F9F5)

data class ChatMessage(
    val sender: String,
    val message: String,
    val time: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GlobalChatApp()
        }
    }
}

@Composable
fun GlobalChatApp() {
    val context = LocalContext.current
    val prefs = remember {
        context.getSharedPreferences("global_chat_settings", android.content.Context.MODE_PRIVATE)
    }

    var selectedTab by remember { mutableStateOf("chat") }
    var selectedLanguage by remember { mutableStateOf(prefs.getString("language", "Türkçe") ?: "Türkçe") }
    var selectedTheme by remember { mutableStateOf(prefs.getString("theme", "Yeşil + Beyaz") ?: "Yeşil + Beyaz") }
    var profileName by remember { mutableStateOf(prefs.getString("profile_name", "GLOBAL CHAT Kullanıcısı") ?: "GLOBAL CHAT Kullanıcısı") }
    var profilePhoto by remember { mutableStateOf(prefs.getString("profile_photo", "") ?: "") }
    var profileRole by remember { mutableStateOf("Kullanıcı") }
    var messageText by remember { mutableStateOf("") }

    LaunchedEffect(selectedLanguage, selectedTheme, profileName) {
        prefs.edit()
            .putString("language", selectedLanguage)
            .putString("theme", selectedTheme)
            .putString("profile_name", profileName)
            .putString("profile_photo", profilePhoto)
            .apply()
    }

    val messages = remember {
        mutableStateListOf(
            ChatMessage("Admin", "GLOBAL CHAT'e hoş geldiniz!", "12:00"),
            ChatMessage("Ali", "Merhaba arkadaşlar!", "12:05")
        )
    }

    val primaryColor = when (selectedTheme) {
        "Altın + Beyaz" -> Color(0xFFB58A32)
        "Mavi + Beyaz" -> Color(0xFF1976D2)
        else -> Green
    }

    val backgroundColor = LightBackground

    val labels = when (selectedLanguage) {
        "Türkmençe" -> listOf("Söhbet", "Profil", "Sazlamalar", "Habar ýaz...")
        "English" -> listOf("Chat", "Profile", "Settings", "Write a message...")
        "Русский" -> listOf("Чат", "Профиль", "Настройки", "Напишите сообщение...")
        else -> listOf("Sohbet", "Profil", "Ayarlar", "Mesaj yaz...")
    }

    MaterialTheme {
        Scaffold(
            containerColor = backgroundColor,
            topBar = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(primaryColor)
                        .padding(18.dp)
                ) {
                    Text(
                        "GLOBAL CHAT",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Connect the World",
                        color = Color.White
                    )
                }
            },
            bottomBar = {
                NavigationBar(
                    containerColor = Color.White
                ) {
                    NavigationBarItem(
                        selected = selectedTab == "chat",
                        onClick = { selectedTab = "chat" },
                        icon = { Text("💬") },
                        label = { Text(labels[0]) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == "profile",
                        onClick = { selectedTab = "profile" },
                        icon = { Text("👤") },
                        label = { Text(labels[1]) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == "settings",
                        onClick = { selectedTab = "settings" },
                        icon = { Text("⚙️") },
                        label = { Text(labels[2]) }
                    )
                }
            }
        ) { padding ->
            when (selectedTab) {
                "chat" -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding)
                            .padding(16.dp)
                    ) {
                        Text(
                            labels[0],
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(12.dp))

                        LazyColumn(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(messages) { msg ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = Color.White
                                    ),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Column(Modifier.padding(14.dp)) {
                                        Text(
                                            msg.sender,
                                            color = primaryColor,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(msg.message, color = Color(0xFF19352A))
                                        Text(
                                            msg.time,
                                            fontSize = 11.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = messageText,
                                onValueChange = { messageText = it },
                                modifier = Modifier.weight(1f),
                                placeholder = { Text(labels[3]) },
                                singleLine = true
                            )
                            Spacer(Modifier.width(8.dp))
                            Button(
                                onClick = {
                                    if (messageText.isNotBlank()) {
                                        messages.add(
                                            ChatMessage(
                                                profileName,
                                                messageText,
                                                java.text.SimpleDateFormat(
                                                    "HH:mm",
                                                    java.util.Locale.getDefault()
                                                ).format(java.util.Date())
                                            )
                                        )
                                        messageText = ""
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = primaryColor
                                )
                            ) {
                                Text("➤")
                            }
                        }
                    }
                }

                "profile" -> {
                    val photoPicker = rememberLauncherForActivityResult(
                        contract = ActivityResultContracts.GetContent()
                    ) { uri ->
                        uri?.let {
                            profilePhoto = it.toString()
                            prefs.edit().putString("profile_photo", profilePhoto).apply()
                        }
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding)
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Button(
                            onClick = { photoPicker.launch("image/*") },
                            colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
                        ) {
                            Text(if (profilePhoto.isBlank()) "Fotoğraf Ekle" else "Fotoğrafı Değiştir")
                        }
                        Text(
                            labels[1],
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(20.dp))

                        OutlinedTextField(
                            value = profileName,
                            onValueChange = {
                                profileName = it
                            },
                            label = { Text("Ad Soyad") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.height(12.dp))

                        OutlinedTextField(
                            value = profileRole,
                            onValueChange = { profileRole = it },
                            label = { Text("Görev") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Text(
                            "Görev: $profileRole",
                            fontSize = 16.sp,
                            color = primaryColor
                        )
                    }
                }

                "settings" -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding)
                            .padding(20.dp)
                    ) {
                        Text(
                            labels[2],
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(20.dp))

                        Text("Dil Seçimi", fontWeight = FontWeight.Bold)

                        listOf(
                            "Türkçe",
                            "Türkmençe",
                            "English",
                            "Русский"
                        ).forEach { language ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedLanguage = language
                                    }
                                    .padding(vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = selectedLanguage == language,
                                    onClick = {
                                        selectedLanguage = language
                                    }
                                )
                                Text(language)
                            }
                        }

                        Spacer(Modifier.height(15.dp))

                        Text("Tema Seçimi", fontWeight = FontWeight.Bold)

                        listOf(
                            "Yeşil + Beyaz",
                            "Altın + Beyaz",
                            "Mavi + Beyaz"
                        ).forEach { theme ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedTheme = theme
                                    }
                                    .padding(vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = selectedTheme == theme,
                                    onClick = {
                                        selectedTheme = theme
                                    }
                                )
                                Text(theme)
                            }
                        }
                    }
                }
            }
        }
    }
}
