package com.example.kazikenya.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

data class ChatSummary(
    val id: String,
    val name: String,
    val lastMessage: String,
    val profilePicUrl: String? = null
)

@Composable
fun MessagesScreen(innerPadding: PaddingValues) {
    val sampleChats = listOf(
        ChatSummary("1", "Nairobi Hospital HR", "We received your inquiry. When can you start?", "https://images.unsplash.com/photo-1612349317150-e413f6a5b16d"),
        ChatSummary("2", "Dr. Smith", "Hello, I saw your post about the vacancy...", "https://images.unsplash.com/photo-1559839734-2b71f1e5981a")
    )

    LazyColumn(contentPadding = innerPadding) {
        items(sampleChats) { chat ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { /* Navigate to Chat Details */ }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = chat.profilePicUrl ?: "https://via.placeholder.com/150",
                    contentDescription = null,
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = chat.name, fontWeight = FontWeight.Bold)
                    Text(text = chat.lastMessage, style = MaterialTheme.typography.bodySmall, maxLines = 1)
                }
            }
            Divider(modifier = Modifier.padding(horizontal = 16.dp))
        }
    }
}
