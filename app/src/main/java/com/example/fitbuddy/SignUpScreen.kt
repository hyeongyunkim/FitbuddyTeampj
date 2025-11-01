package com.example.fitbuddy

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitbuddy.ui.theme.FitBuddyTheme

@Composable
fun SignUpScreen(
    onSubmit: (email: String, name: String, pw: String) -> Unit = { _, _, _ -> }
) {
    var email by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var pw by remember { mutableStateOf("") }
    var pwConfirm by remember { mutableStateOf("") }

    val scroll = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFFF2F8F3))
                .padding(24.dp)
                .verticalScroll(scroll)
        ) {
            Text("FitBuddy 회원가입", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text("당신의 피트니스 여정을 시작하세요!", fontSize = 14.sp, color = Color(0xFF6B7280))
            Spacer(Modifier.height(20.dp))

            Text("이메일", fontSize = 12.sp, color = Color(0xFF9CA3AF))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("example@gmail.com") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))
            Text("이름", fontSize = 12.sp, color = Color(0xFF9CA3AF))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))
            Text("비밀번호", fontSize = 12.sp, color = Color(0xFF9CA3AF))
            OutlinedTextField(
                value = pw,
                onValueChange = { pw = it },
                placeholder = { Text("8자 이상 입력해주세요") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))
            Text("비밀번호 확인", fontSize = 12.sp, color = Color(0xFF9CA3AF))
            val isPwMismatch = pwConfirm.isNotEmpty() && pwConfirm != pw
            OutlinedTextField(
                value = pwConfirm,
                onValueChange = { pwConfirm = it },
                placeholder = { Text("비밀번호를 다시 입력해주세요") },
                singleLine = true,
                isError = isPwMismatch,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            if (isPwMismatch) {
                Text(
                    "비밀번호가 일치하지 않습니다",
                    color = Color(0xFFD14343),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            Spacer(Modifier.height(20.dp))
            Button(
                onClick = { if (!isPwMismatch) onSubmit(email, name, pw) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp)
            ) {
                Text("회원가입")
            }

            Spacer(Modifier.height(18.dp))
            Text("이미 계정이 있으신가요? 로그인", color = Color(0xFF6B7280), fontSize = 12.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSignUpScreen() {
    FitBuddyTheme { SignUpScreen() }
}
