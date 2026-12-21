package com.globalchat.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFFF7F9F5)
private val CardColor = Color(0xFFFFFFFF)
private val Blue = Color(0xFF138653)
private val Gold = Color(0xFF138653)

data class ChatMessage(val user: String, val message: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GlobalChatApp() }
    }
}

@Composable
fun GlobalChatApp() {
    var message by remember { mutableStateOf("") }
    val messages = remember {
        mutableStateListOf(
            ChatMessage("Merjen", "Herkese merhaba!"),
            ChatMessage("WildWolf_836", "Selam 👋"),
            ChatMessage("BraveTiger_17", "Merhaba arkadaşlar"),
            ChatMessage("Global Admin", "GLOBAL CHAT'e hoş geldiniz!")
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(CardColor, RoundedCornerShape(22.dp))
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("🌍", fontSize = 30.sp)
            Spacer(Modifier.width(12.dp))
            Column {
                Text("GLOBAL CHAT", color = Gold, fontSize = 23.sp)
                Text("Dünya ile bağlantıda kal", color = Color(0xFF527064), fontSize = 12.sp)
            }
        }

        Spacer(Modifier.height(14.dp))

        Text(
            "🟢  ${messages.size + 17} kişi çevrimiçi",
            color = Color(0xFF80DDB0),
            modifier = Modifier
                .fillMaxWidth()
                .background(CardColor, RoundedCornerShape(16.dp))
                .padding(16.dp)
        )

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages) { item ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CardColor, RoundedCornerShape(16.dp))
                        .padding(13.dp)
                ) {
                    Text(item.user, color = Blue, fontSize = 14.sp)
                    Spacer(Modifier.height(5.dp))
                    Text(item.message, color = Color(0xFF19352A), fontSize = 16.sp)
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(CardColor, RoundedCornerShape(28.dp))
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = message,
                onValueChange = { message = it },
                placeholder = { Text("Herkese yazın...") },
                modifier = Modifier.weight(1f),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedTextColor = Color(0xFF19352A),
                    unfocusedTextColor = Color(0xFF19352A)
                )
            )

            Button(
                onClick = {
                    if (message.isNotBlank()) {
                        messages.add(ChatMessage("Ben", message.trim()))
                        message = ""
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Blue),
                shape = CircleShape
            ) {
                Text("➤", fontSize = 20.sp)
            }
        }
    }
}
