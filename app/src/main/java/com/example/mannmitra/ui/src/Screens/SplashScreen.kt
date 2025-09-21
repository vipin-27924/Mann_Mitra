package com.example.mannmitra.ui.theme.src.Screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

// Re-using colors for consistency
val darkBlue = Color(0xFF0D0D2B)
val darkPurple = Color(0xFF1D1D4A)
val lightBlue = Color(0xFF63B4FF)
val purple = Color(0xFF8A2BE2)
val magenta = Color(0xFFD400FF)

@Composable
fun SplashScreen(onAnimationFinished: () -> Unit) {
    val scale = remember { Animatable(0.5f) }
    val alpha = remember { Animatable(0f) }

    // Animate scale and alpha on launch
    LaunchedEffect(key1 = true) {
        scale.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1500, delayMillis = 200)
        )
        // This is where you can add a delay before navigating
        delay(500L)
        onAnimationFinished()
    }
    LaunchedEffect(key1 = true) {
        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1000)
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(darkPurple, darkBlue),
                    radius = 1200f
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        GradientText(
            text = "MannMitr",
            fontSize = 56.sp,
            brush = Brush.linearGradient(colors = listOf(lightBlue, purple, magenta)),
            modifier = Modifier
                .scale(scale.value)
                .alpha(alpha.value)
        )
    }
}

// GradientText needs to be available here or in a shared file.
// For simplicity, I'm duplicating it here with a modifier parameter.
@Composable
fun GradientText(text: String, fontSize: TextUnit, brush: Brush, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = TextStyle(
            brush = brush,
            fontSize = fontSize,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    )
}


@Preview(device = Devices.PIXEL_4)
@Composable
fun SplashScreenPreview() {
    SplashScreen(onAnimationFinished = {})
}
