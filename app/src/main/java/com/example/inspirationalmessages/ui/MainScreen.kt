package com.example.inspirationalmessages.ui

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.example.inspirationalmessages.navigation.AppNavHost
import com.example.inspirationalmessages.ui.navigation.Screen
import com.example.inspirationalmessages.ui.viewmodel.MessageViewModel

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar (
                containerColor = Color.White,
                tonalElevation = NavigationBarDefaults.Elevation
            ) {
                val items = listOf(
                    Screen.Home,
                    Screen.Find,
                    Screen.Post,
                    Screen.Box,
                    Screen.Profile
                )

                items.forEach { screen ->
                    val selected = currentDestination.isInHierarchy(screen.route)
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(
                            screen.icon,
                            contentDescription = screen.title,
                            modifier = Modifier.size(30.dp)) }
                    )
                }
            }
        }
    ) { innerPadding ->
        AppNavHost(
            navController = navController,
            modifier = androidx.compose.ui.Modifier.padding(innerPadding)
        )
    }
}

private fun NavDestination?.isInHierarchy(route: String): Boolean {
    return this?.hierarchy?.any { it.route == route } == true
}
