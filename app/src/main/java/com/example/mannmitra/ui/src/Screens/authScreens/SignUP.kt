package com.example.mannmitra.ui.theme.src.Screens.authScreens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.mannmitra.R
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward


val DarkNavy = Color(0xFF0c1023)
val MidNavy = Color(0xFF12183a)
val InputBackground = Color(0xFF1c2340)
val InputBorder = Color(0xFF3a3f5a)
val TextGray = Color(0xFF8a8e9e)
val LightPurple = Color(0xFFc8c7ff)
val TealAccent = Color(0xFF21E9C5)


val TealGradientStart = Color(0xFF18D2B8)
val BlueGradientEnd = Color(0xFF0A84D1)


@Composable
fun SignInScreen() {

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }
    var isPasswordVisible by remember { mutableStateOf(false) }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(DarkNavy, MidNavy)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.Center
        ) {


            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 40.dp)
            ) {
                Icon(
                    painter = painterResource(id=R.drawable.logomain),
                    contentDescription = "App Logo",
                    tint = TealAccent,
                    modifier = Modifier.size(40.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "MannMitra",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Welcome back",
                        color = TextGray,
                        fontSize = 14.sp
                    )
                }
            }

            Text(
                text = "Sign In",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = LightPurple
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Continue your journey to mental wellness",
                fontSize = 16.sp,
                color = TextGray,
                modifier = Modifier.padding(bottom = 30.dp)
            )

            // Username Input Field
            Text(text = "Username", color = TextGray, fontSize = 14.sp, modifier = Modifier.padding(bottom = 8.dp))
            TextField(
                value = username,
                onValueChange = { username = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Enter your username") },
                shape = RoundedCornerShape(10.dp),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = InputBackground,
                    unfocusedContainerColor = InputBackground,
                    disabledContainerColor = InputBackground,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    unfocusedPlaceholderColor = TextGray,
                    focusedPlaceholderColor = TextGray,
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )

            Spacer(modifier = Modifier.height(20.dp))


            Text(text = "Password", color = TextGray, fontSize = 14.sp, modifier = Modifier.padding(bottom = 8.dp))
            TextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Enter your password") },
                shape = RoundedCornerShape(10.dp),
                singleLine = true,
                visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = InputBackground,
                    unfocusedContainerColor = InputBackground,
                    disabledContainerColor = InputBackground,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    unfocusedPlaceholderColor = TextGray,
                    focusedPlaceholderColor = TextGray,
                )
            )


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp, bottom = 30.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = rememberMe,
                        onCheckedChange = { rememberMe = it },
                        colors = CheckboxDefaults.colors(
                            checkedColor = TealAccent,
                            uncheckedColor = InputBorder,
                            checkmarkColor = DarkNavy
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Remember me", color = TextGray)
                }
                Text(
                    text = "Forgot password?",
                    color = TealAccent,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { /* Handle forgot password click */ }
                )
            }

            // Sign In Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(TealGradientStart, BlueGradientEnd)
                        )
                    )
                    .clickable { /* Handle Sign In click */ }
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Sign In",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Sign In",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Sign Up Link
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(text = "Don't have an account? ", color = TextGray)
                Text(
                    text = "Sign up here",
                    color = TealAccent,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { /* Handle Sign Up click */ }
                )
            }
        }
    }
}

// Preview function to see the UI in Android Studio's design view
@Preview(showBackground = true, device = "id:pixel_6")
@Composable
fun SignInScreenPreview() {
    SignInScreen()
}
