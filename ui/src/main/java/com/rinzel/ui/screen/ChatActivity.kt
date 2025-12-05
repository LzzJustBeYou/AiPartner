package com.rinzel.ui.screen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rinzel.core.model.Message
import com.rinzel.core.model.Role
import com.rinzel.ui.viewmodel.ChatViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
@AndroidEntryPoint
class ChatActivity: ComponentActivity() {
    private val viewModel: ChatViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    @Composable
    fun ChatScreen(viewModel: ChatViewModel) {
        val chatList by viewModel.chatList.collectAsState()
        var input by remember { mutableStateOf("") }
        val scrollState = rememberLazyListState()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFFAECEE), Color(0xFFF4F0FF))
                    )
                )
        ) {
            // 顶部栏
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp, start = 20.dp, end = 20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(
                                brush = Brush.linearGradient(
                                    listOf(Color(0xFFB39DDB), Color(0xFFCE93D8))
                                ),
                                shape = CircleShape
                            )
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "AI伴侣",
                            fontSize = 22.sp,
                            color = Color(0xFF5A4A78)
                        )
                        Text(
                            text = "我一直都在，想说什么都可以告诉我～",
                            fontSize = 14.sp,
                            color = Color(0xFF746C84)
                        )
                    }
                }
            }

            // 聊天列表
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 110.dp, bottom = 90.dp),
                state = scrollState
            ) {
                items(chatList) { msg ->
                    ChatBubble(msg)
                }
            }

            // 输入栏
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
                    .background(Color.White.copy(alpha = 0.7f), RoundedCornerShape(50))
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                TextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("想说点什么……") },
                    colors = TextFieldDefaults.textFieldColors(
                        containerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF9575CD), Color(0xFFBA68C8))
                            ),
                            CircleShape
                        )
                        .clickable {
                            if (input.isNotBlank()) {
                                viewModel.sendMessage(input)
                                input = ""
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text("→", color = Color.White, fontSize = 20.sp)
                }
            }
        }

        // 自动滚动到底部
        LaunchedEffect(chatList.size) {
            if (chatList.isNotEmpty()) {
                scrollState.animateScrollToItem(chatList.size - 1)
            }
        }
    }

    @Composable
    fun ChatBubble(message: Message) {
        val isUser = message.role == Role.USER
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
        ) {
            Box(
                modifier = Modifier
                    .background(
                        if (isUser)
                            Brush.linearGradient(listOf(Color(0xFFB39DDB), Color(0xFFD1C4E9)))
                        else Color.White.copy(alpha = 0.8f),
                        RoundedCornerShape(18.dp)
                    )
                    .padding(14.dp)
            ) {
                Text(
                    text = message.content,
                    color = if (isUser) Color.White else Color(0xFF4A4458),
                    fontSize = 16.sp
                )
            }
        }
    }
}