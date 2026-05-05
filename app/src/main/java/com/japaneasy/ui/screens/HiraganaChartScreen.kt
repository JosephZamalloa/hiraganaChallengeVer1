package com.japaneasy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.japaneasy.data.ALL_HIRAGANA
import com.japaneasy.data.HiraganaChar
import com.japaneasy.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HiraganaChartScreen(
    unlockedRomajis: Set<String>,
    onBack: () -> Unit
) {
    val unlockedCount = ALL_HIRAGANA.count { it.romaji in unlockedRomajis }

    Scaffold(
        containerColor = NavyDeep,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Tabla Hiragana", fontWeight = FontWeight.Bold, color = WhiteText)
                        Text(
                            "$unlockedCount / ${ALL_HIRAGANA.size} dominados",
                            fontSize = 12.sp,
                            color = GrayMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = WhiteText)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = NavySurface)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Brush.verticalGradient(listOf(NavyDeep, NavySurface)))
        ) {
            LinearProgressIndicator(
                progress = { unlockedCount.toFloat() / ALL_HIRAGANA.size },
                modifier = Modifier.fillMaxWidth().height(4.dp),
                color = CrimsonRed,
                trackColor = NavyCard
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(5),
                contentPadding = PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(ALL_HIRAGANA) { char ->
                    HiraganaCell(
                        char = char,
                        unlocked = char.romaji in unlockedRomajis
                    )
                }
            }
        }
    }
}

@Composable
private fun HiraganaCell(char: HiraganaChar, unlocked: Boolean) {
    Box(modifier = Modifier.aspectRatio(1f)) {
        Card(
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (unlocked) NavyCard else NavySurface
            ),
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = char.symbol,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (unlocked) WhiteText else GrayMuted.copy(alpha = 0.5f),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = char.romaji,
                    fontSize = 10.sp,
                    color = if (unlocked) GrayMuted else GrayMuted.copy(alpha = 0.3f),
                    textAlign = TextAlign.Center
                )
            }
        }

        if (unlocked) {
            Box(
                modifier = Modifier
                    .size(18.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 2.dp, y = (-2).dp)
                    .background(GreenSuccess, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Check,
                    contentDescription = null,
                    tint = WhiteText,
                    modifier = Modifier.size(12.dp)
                )
            }
        }
    }
}
