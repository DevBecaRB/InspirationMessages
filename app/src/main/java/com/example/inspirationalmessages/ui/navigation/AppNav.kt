package com.example.inspirationalmessages.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.inspirationalmessages.ui.home.Welcome
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.inspirationalmessages.ui.message.MessageScreen
import com.example.inspirationalmessages.ui.navigation.Screen
import com.example.inspirationalmessages.ui.viewmodel.MessageViewModel

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            Welcome(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                onClick = {
                    navController.navigate(Screen.Message.route)
                }
            )
        }

        composable(Screen.Message.route) {
            MessageScreen(
                navController = navController
            )
        }

        composable(Screen.Find.route) {
            // Conteúdo da aba Find
        }
        composable(Screen.Post.route) {
            // Conteúdo da aba Post
        }
        composable(Screen.Box.route) {
            // Conteúdo da aba Box
        }
        composable(Screen.Profile.route) {
            // Conteúdo da aba Profile
        }
    }
}
