package ru.yandex.praktikumchatapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.yandex.praktikumchatapp.data.ChatRepository

class ChatViewModel(
    val isWithReplies: Boolean = true
) : ViewModel() {

    private val repository = ChatRepository()
    private val _stateMessages = MutableStateFlow<List<Message>>(emptyList())
    val stateMessages = _stateMessages.asStateFlow()

    private val _shouldShowKeyboard = MutableStateFlow(false)
    val shouldShowKeyboard = _shouldShowKeyboard.asStateFlow()

    // TODO Задание 4: замените messages и shouldShowKeyboard на state

    init {
        viewModelScope.launch {
            while (isWithReplies) {
                repository.getReplyMessage().collect { response ->

                    val currentMessages = _stateMessages.value
                    _stateMessages.value =
                        currentMessages + Message.OtherMessage(response)

                    if (currentMessages.isEmpty()) {
                        _shouldShowKeyboard.value = true
                    }

                }
            }
        }
    }

    fun sendMyMessage(messageText: String) {
        val currentMessages = _stateMessages.value
        _stateMessages.value = currentMessages + Message.MyMessage(messageText)
    }
}