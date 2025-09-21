package com.example.mannmitra.ui.theme.src.Screens.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


val darkBlue = Color(0xFF0D0D2B)
val darkPurple = Color(0xFF1D1D4A)
val cyan = Color(0xFF00C4FF)
val magenta = Color(0xFFD400FF)
val textGray = Color(0xFFB0B0C0)

@Composable
fun ChatScreen(onNavigateBack: () -> Unit) {
    var message by remember { mutableStateOf("") }
    val suggestionPrompts = listOf(
        "How can I manage my anxiety better?",
        "I've been feeling overwhelmed lately.",
        "Can we talk about improving sleep?",
        "I need help with work-life balance."
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(darkPurple, darkBlue),
                    radius = 1200f
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ChatTopBar(onNavigateBack)

            Spacer(modifier = Modifier.height(64.dp))

            TherapistHeader()

            Spacer(modifier = Modifier.height(32.dp))


            suggestionPrompts.forEach { prompt ->
                SuggestionPrompt(text = prompt)
                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.weight(1f))

            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                placeholder = { Text("Type your message or health concerns...") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = cyan,
                    unfocusedBorderColor = textGray.copy(alpha = 0.5f),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = cyan
                ),
                trailingIcon = {
                    Icon(
                        Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Send",
                        tint = cyan
                    )
                }
            )

            Spacer(modifier = Modifier.height(24.dp))



            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun ChatTopBar(onNavigateBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onNavigateBack) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
        }
        Text(
            text = "AI Therapist",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}

@Composable
fun TherapistHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(cyan.copy(alpha = 0.2f))
                .border(1.dp, cyan, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "AI", color = cyan, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "AI Therapist",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "How can I assist you today?",
            color = textGray,
            fontSize = 14.sp
        )
    }
}

@Composable
fun SuggestionPrompt(text: String) {

    ElevatedButton (
        onClick = { /*TODO*/ },
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = darkPurple,
            contentColor = Color.White
        ),

        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, textGray.copy(alpha = 0.3f))
    ) {
        Text(
            text = text,
            color = Color.White,
            modifier = Modifier.padding(vertical = 8.dp),
            textAlign = TextAlign.Start,
        )
        Spacer(modifier = Modifier.weight(1f))
    }
}




@Preview(showBackground = true, device = Devices.PIXEL_4)
@Composable
fun ChatScreenPreview() {
    ChatScreen(onNavigateBack = {})
}
