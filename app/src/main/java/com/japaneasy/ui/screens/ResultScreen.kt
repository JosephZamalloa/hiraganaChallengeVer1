package com.japaneasy.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.japaneasy.data.Difficulty
import com.japaneasy.ui.theme.*

@Composable
fun ResultScreen(
    score: Int,
    correct: Int,
    total: Int,
    difficulty: Difficulty,
    isNewRecord: Boolean,
    onMenu: () -> Unit,
    onRetry: () -> Unit
) {
    val accuracy = if (total > 0) (correct * 100 / total) else 0
    val stars = when {
        accuracy >= 90 -> 3
        accuracy >= 60 -> 2
        else -> 1
    }

    val infiniteTransition = rememberInfiniteTransition(label = "glow")
    val scoreScale by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = 1.05f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "scoreScale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(NavyDeep, NavySurface))),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(32.dp)
        ) {
            if (isNewRecord) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = GoldAccent.copy(alpha = 0.2f)
                ) {
                    Text(
                        "🏆 ¡NUEVO RÉCORD!",
                        color = GoldAccent,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                    )
                }
            }

            Text(
                "⭐".repeat(stars) + "☆".repeat(3 - stars),
                fontSize = 40.sp
            )

            Text(
                score.toString(),
                fontSize = 80.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (isNewRecord) GoldAccent else WhiteText,
                modifier = Modifier.scale(if (isNewRecord) scoreScale else 1f)
            )

            Text("puntos", color = GrayMuted, fontSize = 16.sp)

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatRow("Dificultad", difficulty.label)
                    StatRow("Correctas", "$correct / $total")
                    StatRow("Precisión", "$accuracy%")
                }
            }

            val motivationMsg = when {
                accuracy == 100 -> "¡Perfecto! ¡Eres increíble! 🎌"
                accuracy >= 80 -> "¡Muy bien! Sigue practicando 💪"
                accuracy >= 60 -> "¡Buen intento! La práctica hace al maestro 📖"
                else -> "¡No te rindas! Cada error es aprendizaje 🌱"
            }
            Text(
                motivationMsg,
                color = GrayMuted,
                textAlign = TextAlign.Center,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = CrimsonRed),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("Reintentar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            OutlinedButton(
                onClick = onMenu,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = WhiteText),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("Menú principal", fontSize = 16.sp)
            }
        }
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = GrayMuted, fontSize = 14.sp)
        Text(value, color = WhiteText, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}
