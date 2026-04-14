package com.pdm0126.taller01_00111522

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pdm0126.taller01_00111522.ui.theme.AndroidPediaByHernandezTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidPediaByHernandezTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   AndroidPediaApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AndroidPediaApp(modifier: Modifier = Modifier) {
    var currentScreen by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }

    Column(modifier = modifier.fillMaxSize()) {
        TopBar()

        when (currentScreen) {
            0 -> WelcomeScreen(onStart = { currentScreen = 1 })
            1 -> QuizScreen(onFinished = { finalScore ->
                score = finalScore
                currentScreen = 2
            })
            2 -> ResultScreen(finalScore = score, onRestart = {
                score = 0
                currentScreen = 0
            })
        }
    }
}

@Composable
fun TopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(Color(0xFF6200EE)),
        contentAlignment = Alignment.Center
    ) {
        Text("AndroidPedia", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun WelcomeScreen(onStart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("¿Cuánto sabes de Android?", fontSize = 22.sp, textAlign = TextAlign.Center)
        Spacer(Modifier.height(32.dp))

        Text("Estudiante: Anderson Hernández", fontWeight = FontWeight.Medium)
        Text("Carnet: 00111522")

        Spacer(Modifier.height(48.dp))
        Button(onClick = onStart) {
            Text("Comenzar Quiz")
        }
    }
}

@Composable
fun QuizScreen(onFinished: (Int) -> Unit) {
    var currentIndex by remember { mutableIntStateOf(0) }
    var currentScore by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var answered by remember { mutableStateOf(false) }

    val currentQuestion = quizQuestions[currentIndex]

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Pregunta ${currentIndex + 1} de 3")
            Text("Puntaje: $currentScore/3")
        }

        Spacer(Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(4.dp)) {
            Text(
                text = currentQuestion.question,
                modifier = Modifier.padding(16.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(24.dp))

        currentQuestion.options.forEach { option ->
            val isCorrect = option == currentQuestion.correctAnswer
            val isSelected = option == selectedOption

            val buttonColor = when {
                !answered -> Color.LightGray
                isCorrect -> Color(0xFF4CAF50)
                isSelected && !isCorrect -> Color(0xFFF44336)
                else -> Color.LightGray
            }

            Button(
                onClick = {
                    if (!answered) {
                        selectedOption = option
                        answered = true
                        if (isCorrect) currentScore++
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                enabled = !answered,
                colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(option, color = Color.Black)
            }
        }

        if (answered) {
            Spacer(Modifier.height(16.dp))
            Text("Dato curioso: ${currentQuestion.funFact}", fontSize = 14.sp)
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = {
                    if (currentIndex < 2) {
                        currentIndex++
                        answered = false
                        selectedOption = null
                    } else {
                        onFinished(currentScore)
                    }
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(if (currentIndex < 2) "Siguiente" else "Ver Resultado")
            }
        }
    }
}

@Composable
fun ResultScreen(finalScore: Int, onRestart: () -> Unit) {
    val message = when (finalScore) {
        3 -> "¡Excelente! Eres un experto en Android."
        2 -> "¡Muy bien! Conoces bastante la historia."
        else -> "Sigue estudiando, Android tiene mucho por descubrir."
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Resultado Final", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Text("Obtuviste $finalScore de 3", fontSize = 20.sp)
        Spacer(Modifier.height(8.dp))
        Text(message, textAlign = TextAlign.Center)
        Spacer(Modifier.height(48.dp))
        Button(onClick = onRestart) {
            Text("Reiniciar Quiz")
        }
    }
}