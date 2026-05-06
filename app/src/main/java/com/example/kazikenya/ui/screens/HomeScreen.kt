package com.example.kazikenya.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.kazikenya.model.JobPost
import com.example.kazikenya.ui.components.JobCard

@Composable
fun HomeScreen(innerPadding: PaddingValues) {
    val sampleJobs = listOf(
        JobPost(
            id = "1",
            hospitalName = "Nairobi Hospital",
            description = "Looking for a specialized surgeon.",
            requirements = "5+ years experience, Board certified",
            county = "Nairobi",
            imageUrl = "https://images.unsplash.com/photo-1505751172107-16781498877b",
            postedBy = "Admin",
            userProfilePic = "https://images.unsplash.com/photo-1612349317150-e413f6a5b16d"
        ),
        JobPost(
            id = "2",
            hospitalName = "Mombasa General",
            description = "Pediatrician needed for immediate start.",
            requirements = "2+ years experience",
            county = "Mombasa",
            imageUrl = "https://images.unsplash.com/photo-1551076805-e1869033e561",
            postedBy = "HR Dept",
            userProfilePic = "https://images.unsplash.com/photo-1559839734-2b71f1e5981a"
        )
    )

    LazyColumn(
        contentPadding = innerPadding
    ) {
        items(sampleJobs) { job ->
            JobCard(job = job, onFollowClick = { /* Handle Follow */ })
        }
    }
}
