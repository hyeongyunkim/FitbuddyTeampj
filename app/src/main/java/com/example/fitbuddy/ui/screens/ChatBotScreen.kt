package com.example.fitbuddy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatBotScreen(
    onBack: () -> Unit
) {
    var messageText by remember { mutableStateOf("") }
    var messages by remember {
        mutableStateOf(listOf(
            ChatMessage(
                text = "안녕하세요! 운동에 관해 궁금한 점을 물어보세요 😊",
                isUser = false
            )
        ))
    }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF6366F1))
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "뒤로가기",
                            tint = Color(0xFF1F2937)
                        )
                    }
                    Column(
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text(
                            text = "AI 채팅",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1F2937)
                        )
                        Text(
                            text = "운동 관련 질문을 해보세요",
                            fontSize = 12.sp,
                            color = Color(0xFF9CA3AF)
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color(0xFF6366F1))
                    .padding(16.dp),
                state = listState,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { message ->
                    ChatMessageBubble(message = message)
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        placeholder = {
                            Text(
                                "메시지를 입력하세요...",
                                color = Color(0xFFD1D5DB)
                            )
                        },
                        modifier = Modifier
                            .weight(1f),
                        shape = RoundedCornerShape(24.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = Color(0xFFE5E7EB),
                            focusedBorderColor = Color(0xFF6366F1),
                            unfocusedContainerColor = Color(0xFFF9FAFB),
                            focusedContainerColor = Color(0xFFF9FAFB)
                        ),
                        maxLines = 3
                    )

                    IconButton(
                        onClick = {
                            if (messageText.isNotBlank()) {
                                messages = messages + ChatMessage(messageText, true)

                                val aiResponse = getAIResponse(messageText)
                                messages = messages + ChatMessage(aiResponse, false)

                                messageText = ""

                                coroutineScope.launch {
                                    listState.animateScrollToItem(messages.size - 1)
                                }
                            }
                        },
                        modifier = Modifier
                            .size(56.dp)
                            .background(Color(0xFF6366F1), RoundedCornerShape(28.dp)),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "전송",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ChatMessageBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            shape = RoundedCornerShape(
                topStart = 20.dp,
                topEnd = 20.dp,
                bottomStart = if (message.isUser) 20.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 20.dp
            ),
            color = if (message.isUser) Color.White else Color(0xFFEEF2FF),
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text = message.text,
                modifier = Modifier.padding(16.dp),
                fontSize = 14.sp,
                color = if (message.isUser) Color(0xFF1F2937) else Color(0xFF4338CA),
                lineHeight = 20.sp
            )
        }
    }
}

fun getAIResponse(userMessage: String): String {
    return when {
        userMessage.contains("스쿼트", ignoreCase = true) ->
            "스쿼트는 하체 운동의 기본이에요! 무릎이 발끝을 넘지 않도록 주의하고, 허리를 곧게 펴세요. 처음에는 10-15회씩 3세트부터 시작하는 걸 추천해요! 💪"
        userMessage.contains("플랭크", ignoreCase = true) ->
            "플랭크는 코어를 강화하는 최고의 운동이에요! 몸이 일직선이 되도록 유지하고, 처음엔 30초씩 해보세요. 점차 시간을 늘려가면 됩니다! 🔥"
        userMessage.contains("다이어트", ignoreCase = true) || userMessage.contains("살", ignoreCase = true) ->
            "건강한 다이어트는 운동과 식단 관리가 함께 가야 해요. 유산소 운동과 근력 운동을 병행하고, 균형잡힌 식사를 하는 것이 중요합니다! 🥗"
        userMessage.contains("추천", ignoreCase = true) ->
            "초보자에게는 걷기, 스쿼트, 플랭크, 푸시업을 추천해요. 이 운동들은 집에서도 할 수 있고, 전신 운동 효과가 좋아요! 😊"
        else ->
            "좋은 질문이에요! 운동은 꾸준함이 가장 중요합니다. 무리하지 말고, 자신의 페이스에 맞춰서 천천히 시작해보세요! 화이팅! 💪✨"
    }
}