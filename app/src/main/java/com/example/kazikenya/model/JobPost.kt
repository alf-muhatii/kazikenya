package com.example.kazikenya.model

data class JobPost(
    val id: String,
    val hospitalName: String,
    val description: String,
    val requirements: String,
    val county: String,
    val imageUrl: String? = null,
    val postedBy: String,
    val userProfilePic: String? = null
)
