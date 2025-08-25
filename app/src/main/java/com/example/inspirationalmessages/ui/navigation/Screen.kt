package com.example.inspirationalmessages.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Message : Screen("message", "Message", Icons.Default.Home)
    object Find : Screen("find", "Find", Icons.Default.Search)
    object Post : Screen("post", "Post", Icons.Default.Add)
    object Box : Screen("box", "Box", Icons.Default.Notifications)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
}
