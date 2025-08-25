package com.example.inspirationalmessages

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.inspirationalmessages.ui.MainScreen
import com.example.inspirationalmessages.ui.theme.InspirationalMessagesTheme
import com.example.inspirationalmessages.ui.viewmodel.MessageViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val messageViewModel: MessageViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        messageViewModel.populateIfEmpty()

        setContent {
            InspirationalMessagesTheme {
                MainScreen()
            }
        }
    }

}

