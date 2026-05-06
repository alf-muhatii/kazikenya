package com.example.kazikenya.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kazikenya.model.JobPost
import com.example.kazikenya.ui.components.JobCard

@Composable
fun SearchScreen(innerPadding: PaddingValues) {
    var searchQuery by remember { mutableStateOf("") }
    
    val allJobs = listOf(
        JobPost("1", "Nairobi Hospital", "Surgeon needed", "5+ years", "Nairobi", null, "Admin"),
        JobPost("2", "Mombasa General", "Pediatrician", "2 years", "Mombasa", null, "HR"),
        JobPost("3", "Kisumu Specialists", "Nurse", "1 year", "Kisumu", null, "Staff"),
    )

    val filteredJobs = allJobs.filter { 
        it.hospitalName.contains(searchQuery, ignoreCase = true) || 
        it.county.contains(searchQuery, ignoreCase = true) 
    }

    Column(modifier = Modifier.padding(innerPadding)) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            placeholder = { Text("Search by hospital or county...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true
        )

        LazyColumn {
            items(filteredJobs) { job ->
                JobCard(job = job, onFollowClick = {})
            }
        }
    }
}
