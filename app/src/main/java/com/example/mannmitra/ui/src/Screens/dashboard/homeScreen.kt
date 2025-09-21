




import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Define the color scheme based on the image
val darkBlue = Color(0xFF0D0D2B)
val darkPurple = Color(0xFF1D1D4A)
val cyan = Color(0xFF00C4FF)
val magenta = Color(0xFFD400FF)
val purple = Color(0xFF8A2BE2)
val lightBlue = Color(0xFF63B4FF)
val selectedYellow = Color(0xFFFFD700)
val textGray = Color(0xFFB0B0C0)

@Composable
fun MentalHealthAppScreen() {
    var selectedMood by remember { mutableStateOf("Peaceful") }
    var sliderPosition by remember { mutableStateOf(0.5f) }

    val moods = listOf("Down", "Content", "Peaceful", "Happy", "Excited")
    val emojis = listOf("😔", "🙂", "😌", "😊", "🤩")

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
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            TopBar()
            Spacer(modifier = Modifier.weight(1f))


            AppTag()
            Spacer(modifier = Modifier.height(24.dp))
            GradientText(
                text = "Find Peace\nof Mind",
                fontSize = 56.sp,
                brush = Brush.linearGradient(colors = listOf(lightBlue, purple, magenta))
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Experience AI-powered emotional support that listens, understands, and guides you",
                color = textGray,
                textAlign = TextAlign.Center,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(48.dp))
            Text(
                text = "Whatever you're feeling, we're here to listen",
                color = Color.White,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(24.dp))


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                moods.forEachIndexed { index, mood ->
                    MoodItem(
                        emoji = emojis[index],
                        label = mood,
                        isSelected = selectedMood == mood,
                        onSelect = {
                            selectedMood = mood
                            sliderPosition = index / (moods.size - 1).toFloat()
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            Slider(
                value = sliderPosition,
                onValueChange = {
                    sliderPosition = it
                    val index = (it * (moods.size - 1)).toInt()
                    selectedMood = moods[index]
                },
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = cyan,
                    inactiveTrackColor = Color.White.copy(alpha = 0.3f)
                ),
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(48.dp))

            // Bottom button
            GradientButton(
                text = "Begin Your Journey",
                onClick = { }
            )
            Spacer(modifier = Modifier.weight(1f))
        }

        SideElements()
    }
}

@Composable
fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Mann Mitra",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.weight(1f))
        TextButton(onClick = { /*TODO*/ }) {
            Text("Features", color = Color.White)
        }
        TextButton(onClick = { /*TODO*/ }) {
            Text("About", color = Color.White)
        }


        }
    }

@Composable
fun AppTag() {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.1f))
            .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = "✦ Your AI Agent Mental Health Companion",
            color = Color.White,
            fontSize = 12.sp
        )
    }
}

@Composable
fun GradientText(text: String, fontSize: TextUnit, brush: Brush) {
    Text(
        text = text,
        style = TextStyle(
            brush = brush,
            fontSize = fontSize,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            lineHeight = (fontSize.value * 1.1).sp
        )
    )
}

@Composable
fun MoodItem(emoji: String, label: String, isSelected: Boolean, onSelect: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onSelect)
    ) {
        Text(
            text = emoji,
            fontSize = 32.sp,
            modifier = Modifier
                .background(
                    if (isSelected) selectedYellow.copy(alpha = 0.2f) else Color.Transparent,
                    CircleShape
                )
                .padding(8.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            color = if (isSelected) selectedYellow else textGray,
            fontSize = 12.sp
        )
    }
}


@Composable
fun GradientButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = PaddingValues(),
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .background(
                brush = Brush.horizontalGradient(listOf(cyan, magenta)),
                shape = RoundedCornerShape(50)
            )
            .clip(RoundedCornerShape(50))
    ) {
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 16.dp)
        )
    }
}

@Composable
fun BoxScope.SideElements() {

    Column(
        modifier = Modifier
            .align(Alignment.BottomStart)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

    }
}

@Preview(showBackground = true, device = Devices.PIXEL_4)
@Composable
fun WelcomeScreen() {
    MentalHealthAppScreen()
}

