package com.rinzel.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rinzel.core.ai.ChatManager
import com.rinzel.core.model.Message
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatManager: ChatManager
): ViewModel()  {
    private val _chatList = MutableStateFlow<List<Message>>(emptyList())
    val chatList: StateFlow<List<Message>> = _chatList

    init {
        // 初始化历史消息
        viewModelScope.launch {
            val messages = chatManager.getRecentMessages()
            _chatList.value = messages
        }
    }

    fun sendMessage(userText: String) {
        viewModelScope.launch {
            chatManager.sendMessage(userText)

            _chatList.value = chatManager.getRecentMessages()
        }
    }

}