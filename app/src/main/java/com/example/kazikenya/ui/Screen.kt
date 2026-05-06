package com.example.kazikenya.ui

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "Home")
    object Search : Screen("search", "Search")
    object Messages : Screen("messages", "Messages")
    object Profile : Screen("profile", "Profile")
    object CreatePost : Screen("create_post", "Create Post")
}
