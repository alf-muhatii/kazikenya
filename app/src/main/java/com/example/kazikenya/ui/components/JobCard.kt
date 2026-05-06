package com.example.kazikenya.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.kazikenya.model.JobPost

@Composable
fun JobCard(job: JobPost, onFollowClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .padding(12.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = job.userProfilePic ?: "https://via.placeholder.com/150",
                    contentDescription = "Profile Pic",
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = job.hospitalName, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(text = job.county, fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary)
                }
                Button(onClick = onFollowClick, shape = RoundedCornerShape(20.dp)) {
                    Text(text = "Follow")
                }
            }

            job.imageUrl?.let {
                AsyncImage(
                    model = it,
                    contentDescription = "Job Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = "Requirements:", fontWeight = FontWeight.SemiBold)
                Text(text = job.requirements, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = job.description, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
