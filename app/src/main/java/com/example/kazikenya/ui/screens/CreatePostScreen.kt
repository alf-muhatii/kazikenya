package com.example.kazikenya.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CreatePostScreen(innerPadding: PaddingValues, onPostCreated: () -> Unit) {
    var hospitalName by remember { mutableStateOf("") }
    var county by remember { mutableStateOf("") }
    var requirements by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Create a New Job Post", style = MaterialTheme.typography.headlineMedium)
        
        OutlinedTextField(
            value = hospitalName,
            onValueChange = { hospitalName = it },
            label = { Text("Hospital Name") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = county,
            onValueChange = { county = it },
            label = { Text("County") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = requirements,
            onValueChange = { requirements = it },
            label = { Text("Requirements") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )
        
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Job Description") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Button(
            onClick = { 
                // In a real app, save the post here
                onPostCreated() 
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Post Job")
        }
    }
}
