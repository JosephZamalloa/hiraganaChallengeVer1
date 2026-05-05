package com.japaneasy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.japaneasy.data.Difficulty
import com.japaneasy.data.UserPreferences
import com.japaneasy.ui.theme.*

@Composable
fun MenuScreen(
    prefs: UserPreferences,
    onDifficultySelected: (Difficulty) -> Unit,
    onChartClick: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = NavyDeep,
        bottomBar = {
            NavigationBar(containerColor = NavySurface) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Menú") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CrimsonRed,
                        selectedTextColor = CrimsonRed,
                        indicatorColor = NavyCard
                    )
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1; onChartClick() },
                    icon = { Icon(Icons.Default.Book, null) },
                    label = { Text("Hiragana") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CrimsonRed,
                        selectedTextColor = CrimsonRed,
                        indicatorColor = NavyCard
                    )
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Spacer(Modifier.height(8.dp))

            Column {
                Text(
                    "¡Hola, ${prefs.username}! 👋",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = WhiteText
                )
                val unlocked = prefs.getUnlockedChars().size
                Text(
                    "$unlocked / 46 símbolos dominados",
                    color = GrayMuted,
                    fontSize = 14.sp
                )
            }

            Text(
                "Selecciona dificultad",
                fontSize = 16.sp,
                color = GrayMuted,
                fontWeight = FontWeight.SemiBold
            )

            DifficultyCard(
                difficulty = Difficulty.EASY,
                emoji = "🌸",
                gradient = listOf(Color(0xFF1a6b3c), Color(0xFF0d4a2a)),
                bestScore = prefs.getBestScore(Difficulty.EASY),
                onClick = { onDifficultySelected(Difficulty.EASY) }
            )
            DifficultyCard(
                difficulty = Difficulty.MEDIUM,
                emoji = "⛩️",
                gradient = listOf(Color(0xFF6b4a1a), Color(0xFF4a2a0d)),
                bestScore = prefs.getBestScore(Difficulty.MEDIUM),
                onClick = { onDifficultySelected(Difficulty.MEDIUM) }
            )
            DifficultyCard(
                difficulty = Difficulty.HARD,
                emoji = "🗡️",
                gradient = listOf(Color(0xFF6b1a1a), Color(0xFF4a0d0d)),
                bestScore = prefs.getBestScore(Difficulty.HARD),
                onClick = { onDifficultySelected(Difficulty.HARD) }
            )
        }
    }
}

@Composable
private fun DifficultyCard(
    difficulty: Difficulty,
    emoji: String,
    gradient: List<Color>,
    bestScore: Int,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().height(100.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.horizontalGradient(gradient))
                .padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(emoji, fontSize = 36.sp)
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        difficulty.label,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 20.sp,
                        color = WhiteText
                    )
                    Text(
                        difficulty.description,
                        fontSize = 12.sp,
                        color = WhiteText.copy(alpha = 0.75f)
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    if (bestScore > 0) {
                        Text("Mejor", fontSize = 11.sp, color = WhiteText.copy(0.6f))
                        Text(
                            bestScore.toString(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = GoldAccent
                        )
                    } else {
                        Text(
                            "¡Jugar!",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = WhiteText.copy(0.8f)
                        )
                    }
                }
            }
        }
    }
}
