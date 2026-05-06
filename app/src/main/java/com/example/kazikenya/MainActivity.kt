package com.example.kazikenya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.kazikenya.ui.Screen
import com.example.kazikenya.ui.screens.*
import com.example.kazikenya.ui.theme.KazikenyaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KazikenyaTheme {
                val navController = rememberNavController()
                val items = listOf(
                    Screen.Home,
                    Screen.Search,
                    Screen.Messages,
                    Screen.Profile
                )

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            val navBackStackEntry by navController.currentBackStackEntryAsState()
                            val currentDestination = navBackStackEntry?.destination
                            items.forEach { screen ->
                                NavigationBarItem(
                                    icon = {
                                        Icon(
                                            imageVector = when (screen) {
                                                Screen.Home -> Icons.Default.Home
                                                Screen.Search -> Icons.Default.Search
                                                Screen.Messages -> Icons.Default.Email
                                                Screen.Profile -> Icons.Default.Person
                                                else -> Icons.Default.Home
                                            },
                                            contentDescription = null
                                        )
                                    },
                                    label = { Text(screen.title) },
                                    selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                                    onClick = {
                                        navController.navigate(screen.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route
                    ) {
                        composable(Screen.Home.route) { HomeScreen(innerPadding) }
                        composable(Screen.Search.route) { SearchScreen(innerPadding) }
                        composable(Screen.Messages.route) { MessagesScreen(innerPadding) }
                        composable(Screen.Profile.route) {
                            ProfileScreen(innerPadding) {
                                navController.navigate(Screen.CreatePost.route)
                            }
                        }
                        composable(Screen.CreatePost.route) {
                            CreatePostScreen(innerPadding) {
                                navController.popBackStack()
                            }
                        }
                    }
                }
            }
        }
    }
}
