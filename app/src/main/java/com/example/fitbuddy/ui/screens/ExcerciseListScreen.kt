package com.example.fitbuddy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Exercise(
    val name: String,
    val description: String,
    val duration: String,
    val difficulty: String,
    val difficultyColor: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseListScreen(
    category: String,
    onBackToHome: () -> Unit,
    onBack: () -> Unit,
    onExerciseClick: (Exercise) -> Unit
) {
    val exercisesByCategory = mapOf(
        "full_body" to listOf(
            Exercise("플랭크", "전신 안정성과 코어 강화", "8분", "중급", Color(0xFFFF6B6B)),
            Exercise("버피테스트", "전신을 사용하는 고강도 운동", "10분", "고급", Color(0xFFFF6B6B)),
            Exercise("마운틴 클라이머", "전신 유산소 및 코어 강화", "12분", "중급", Color(0xFFFF6B6B))
        ),
        "upper_body" to listOf(
            Exercise("푸시업", "가슴과 팔 근력 강화", "10분", "초급", Color(0xFFFFA500)),
            Exercise("풀업", "등과 이두 근력 강화", "8분", "고급", Color(0xFFFF6B6B)),
            Exercise("딥스", "삼두와 가슴 강화", "12분", "중급", Color(0xFFFFA500))
        ),
        "lower_body" to listOf(
            Exercise("스쿼트", "하체 전체 근력 강화", "15분", "초급", Color(0xFF4CAF50)),
            Exercise("런지", "다리 균형과 근력", "12분", "중급", Color(0xFFFFA500)),
            Exercise("레그 레이즈", "하복부와 고관절 강화", "10분", "중급", Color(0xFFFFA500))
        ),
        "core" to listOf(
            Exercise("크런치", "복근 집중 강화", "8분", "초급", Color(0xFF4CAF50)),
            Exercise("러시안 트위스트", "복사근 강화", "10분", "중급", Color(0xFFFFA500)),
            Exercise("레그 레이즈", "하복부 강화", "12분", "고급", Color(0xFFFF6B6B))
        )
    )

    val exercises = exercisesByCategory[category] ?: emptyList()

    val categoryTitle = when(category) {
        "full_body" -> "전신 운동"
        "upper_body" -> "상체 운동"
        "lower_body" -> "하체 운동"
        "core" -> "복부 운동"
        else -> "운동"
    }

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
                color = Color(0xFF6366F1)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "뒤로가기",
                            tint = Color.White
                        )
                    }

                    IconButton(onClick = onBackToHome) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "홈으로",
                            tint = Color.White
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = categoryTitle,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "원하는 운동을 선택해주세요",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                exercises.forEach { exercise ->
                    Card(
                        onClick = { onExerciseClick(exercise) },
                        modifier = Modifier
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = exercise.name,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1F2937)
                                )

                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = exercise.difficultyColor.copy(alpha = 0.15f)
                                ) {
                                    Text(
                                        text = exercise.difficulty,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = exercise.difficultyColor
                                    )
                                }
                            }

                            Text(
                                text = exercise.description,
                                fontSize = 14.sp,
                                color = Color(0xFF6B7280)
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = null,
                                    tint = Color(0xFF9CA3AF),
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = exercise.duration,
                                    fontSize = 13.sp,
                                    color = Color(0xFF6B7280)
                                )
                            }

                            Button(
                                onClick = { onExerciseClick(exercise) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(44.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF6366F1)
                                )
                            ) {
                                Text(
                                    text = "시작하기",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.White
                    ),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = androidx.compose.ui.graphics.SolidColor(Color.White)
                    )
                ) {
                    Text(
                        text = "카테고리로 돌아가기",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}