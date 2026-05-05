package com.japaneasy.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.japaneasy.data.Difficulty
import com.japaneasy.data.HiraganaChar
import com.japaneasy.data.Question
import com.japaneasy.data.buildQuestions
import com.japaneasy.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun QuizScreen(
    difficulty: Difficulty,
    onFinish: (score: Int, correct: Int, total: Int, pool: List<HiraganaChar>) -> Unit
) {
    val (pool, questions) = remember { buildQuestions(difficulty) }

    var currentIndex by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<HiraganaChar?>(null) }
    var isCorrectFeedback by remember { mutableStateOf<Boolean?>(null) }
    var finishTriggered by remember { mutableStateOf(false) }

    // Capture values at finish time to avoid stale closure issues
    val finishRef = remember { mutableStateOf<(() -> Unit)?>(null) }
    finishRef.value = {
        if (!finishTriggered) {
            finishTriggered = true
            val timeBonus = maxOf(0, (difficulty.timeLimitSeconds - elapsedSeconds) * 2)
            val score = correctCount * 100 + timeBonus
            onFinish(score, correctCount, questions.size, pool)
        }
    }

    // Countdown timer
    LaunchedEffect(Unit) {
        while (elapsedSeconds < difficulty.timeLimitSeconds && !finishTriggered) {
            delay(1000)
            elapsedSeconds++
        }
        // Time's up
        delay(200)
        finishRef.value?.invoke()
    }

    // Auto-advance after selecting an answer
    LaunchedEffect(selectedOption) {
        if (selectedOption != null && !finishTriggered) {
            delay(750)
            if (currentIndex + 1 >= questions.size) {
                finishRef.value?.invoke()
            } else {
                currentIndex++
                selectedOption = null
                isCorrectFeedback = null
            }
        }
    }

    val currentQuestion = questions.getOrNull(currentIndex)
    val remaining = maxOf(0, difficulty.timeLimitSeconds - elapsedSeconds)
    val progress = currentIndex.toFloat() / questions.size

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(NavyDeep, NavySurface)))
    ) {
        if (currentQuestion != null && !finishTriggered) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${currentIndex + 1} / ${questions.size}",
                        color = GrayMuted,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp
                    )
                    TimerBadge(remaining, difficulty.timeLimitSeconds)
                    Text(
                        "✓ $correctCount",
                        color = GreenSuccess,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth().height(6.dp),
                    color = CrimsonRed,
                    trackColor = NavyCard,
                )

                Spacer(Modifier.height(8.dp))

                Text("¿Cómo se lee este símbolo?", color = GrayMuted, fontSize = 14.sp)

                SymbolCard(currentQuestion.correct.symbol, isCorrectFeedback)

                Spacer(Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    currentQuestion.options.forEach { option ->
                        val state = when {
                            selectedOption == null -> AnswerState.IDLE
                            option.romaji == selectedOption?.romaji && isCorrectFeedback == true -> AnswerState.CORRECT
                            option.romaji == selectedOption?.romaji && isCorrectFeedback == false -> AnswerState.WRONG
                            option.romaji == currentQuestion.correct.romaji && selectedOption != null -> AnswerState.CORRECT
                            else -> AnswerState.DIMMED
                        }
                        AnswerCard(
                            text = option.romaji,
                            state = state,
                            onClick = {
                                if (selectedOption == null && !finishTriggered) {
                                    selectedOption = option
                                    val correct = option.romaji == currentQuestion.correct.romaji
                                    isCorrectFeedback = correct
                                    if (correct) correctCount++
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TimerBadge(remaining: Int, total: Int) {
    val color = when {
        remaining > total / 2 -> GreenSuccess
        remaining > total / 4 -> GoldAccent
        else -> CrimsonRed
    }
    Surface(shape = RoundedCornerShape(20.dp), color = color.copy(alpha = 0.15f)) {
        Text(
            text = "${remaining}s",
            color = color,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun SymbolCard(symbol: String, feedback: Boolean?) {
    val bgColor = when (feedback) {
        true -> GreenSuccess.copy(alpha = 0.2f)
        false -> RedWrong.copy(alpha = 0.2f)
        null -> NavyCard
    }
    val borderColor = when (feedback) {
        true -> GreenSuccess
        false -> RedWrong
        null -> Color.Transparent
    }
    val scale by animateFloatAsState(
        targetValue = if (feedback != null) 0.95f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "symbolScale"
    )

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        modifier = Modifier
            .size(200.dp)
            .scale(scale)
            .border(2.dp, borderColor, RoundedCornerShape(24.dp))
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = symbol,
                fontSize = 100.sp,
                fontWeight = FontWeight.Bold,
                color = WhiteText,
                textAlign = TextAlign.Center
            )
        }
    }
}

enum class AnswerState { IDLE, CORRECT, WRONG, DIMMED }

@Composable
private fun AnswerCard(
    text: String,
    state: AnswerState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = when (state) {
        AnswerState.IDLE -> NavyCard
        AnswerState.CORRECT -> GreenSuccess.copy(alpha = 0.25f)
        AnswerState.WRONG -> RedWrong.copy(alpha = 0.25f)
        AnswerState.DIMMED -> NavyCard.copy(alpha = 0.4f)
    }
    val borderColor = when (state) {
        AnswerState.CORRECT -> GreenSuccess
        AnswerState.WRONG -> RedWrong
        else -> Color.Transparent
    }
    val textColor = when (state) {
        AnswerState.DIMMED -> GrayMuted
        else -> WhiteText
    }

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        modifier = modifier
            .height(72.dp)
            .border(2.dp, borderColor, RoundedCornerShape(16.dp))
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = text,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                textAlign = TextAlign.Center
            )
        }
    }
}
