package com.example.kazikenya.model

data class User(
    val id: String,
    val name: String,
    val bio: String,
    val profilePicUrl: String? = null,
    val isFollowing: Boolean = false
)
