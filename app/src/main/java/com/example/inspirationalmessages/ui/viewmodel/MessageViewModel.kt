package com.example.inspirationalmessages.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inspirationalmessages.data.local.Message
import com.example.inspirationalmessages.data.local.MessageDao
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


@HiltViewModel
class MessageViewModel @Inject constructor(
    private val dao: MessageDao
) : ViewModel() {

    private val _currentMessage = MutableStateFlow<Message?>(null)
    val currentMessage: StateFlow<Message?> = _currentMessage

    private val initialMessages = listOf(
        Message(
            title = "Believe in Your Journey",
            subtitle = "Every step you take, no matter how small, brings you closer to the life you dream of."
        ),
        Message(
            title = "Strength in Challenges",
            subtitle = "Obstacles are not roadblocks, but stepping stones to your greatest achievements."
        ),
        Message(
            title = "Embrace the Unknown",
            subtitle = "Growth begins the moment you step outside your comfort zone and face uncertainty."
        ),
        Message(
            title = "Your Potential is Limitless",
            subtitle = "The only boundaries that exist are the ones you place on yourself."
        ),
        Message(
            title = "Small Wins Matter",
            subtitle = "Celebrate every little victory, for they are the building blocks of success."
        ),
        Message(
            title = "Resilience is Power",
            subtitle = "It’s not about never falling, but about rising stronger every time you do."
        ),
        Message(
            title = "Focus on Progress",
            subtitle = "Perfection is an illusion; what matters is moving forward, one step at a time."
        ),
        Message(
            title = "Your Story is Unique",
            subtitle = "No one else can live your life or tell your story the way you can."
        ),
        Message(
            title = "Dream Without Limits",
            subtitle = "Your imagination is the blueprint for the reality you can create."
        ),
        Message(
            title = "The Power of Now",
            subtitle = "The present moment is the only place where change can truly begin."
        )
    )

    suspend fun getRandomMessage(): Message? {
        return dao.getRandomMessage()
    }


    fun populateIfEmpty() {
        viewModelScope.launch {
            if (dao.getCount() == 0) {
                dao.insertMessages(initialMessages)
            }
        }
    }

    fun loadRandomMessage() {
        viewModelScope.launch {
            _currentMessage.value = dao.getRandomMessage()
        }
    }
}

