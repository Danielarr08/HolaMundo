package com.example.holamundo.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.tooling.preview.devices.WearDevices
import androidx.compose.ui.tooling.preview.Preview
import com.example.holamundo.R
import com.example.holamundo.presentation.theme.HolaMundoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContent {
            WearApp()
        }
    }
}

@Composable
fun WearApp() {
    HolaMundoTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
        ) {
            // Hora en la parte superior centrada horizontalmente
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                TimeText()
            }

            // Contenido centrado vertical y horizontalmente
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                TypewriterText("¡Hola Mundo!")
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Desde Wear OS 😊",
                    fontSize = 16.sp,
                    color = Color(0xFFCC6699),
                    fontFamily = FontFamily.SansSerif,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun TypewriterText(text: String) {
    var mensajeVisible by remember { mutableStateOf("") }
    var isDeleting by remember { mutableStateOf(false) }
    var index by remember { mutableStateOf(0) }

    LaunchedEffect(text, isDeleting, index) {
        delay(150)
        if (!isDeleting) {
            if (index <= text.length) {
                mensajeVisible = text.take(index)
                index++
            } else {
                delay(1000)
                isDeleting = true
            }
        } else {
            if (index >= 0) {
                mensajeVisible = text.take(index)
                index--
            } else {
                isDeleting = false
            }
        }
    }

    Text(
        text = mensajeVisible,
        fontSize = 24.sp,
        color = Color(0xFFFF69B4),
        fontStyle = FontStyle.Italic,
        fontFamily = FontFamily.Cursive,
        textAlign = TextAlign.Center
    )
}

@Preview(device = WearDevices.SMALL_ROUND, showSystemUi = true)
@Composable
fun DefaultPreview() {
    WearApp()
}
