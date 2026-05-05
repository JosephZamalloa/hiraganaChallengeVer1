package com.japaneasy.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.japaneasy.data.Difficulty
import com.japaneasy.data.UserPreferences
import com.japaneasy.ui.screens.*

@Composable
fun NavGraph(prefs: UserPreferences) {
    val navController = rememberNavController()
    val startDest = if (prefs.isFirstLaunch()) "welcome" else "menu"

    NavHost(navController, startDestination = startDest) {

        composable("welcome") {
            WelcomeScreen(onStart = { name ->
                prefs.username = name
                navController.navigate("menu") {
                    popUpTo("welcome") { inclusive = true }
                }
            })
        }

        composable("menu") {
            MenuScreen(
                prefs = prefs,
                onDifficultySelected = { diff ->
                    navController.navigate("quiz/${diff.name}")
                },
                onChartClick = {
                    navController.navigate("chart")
                }
            )
        }

        composable(
            "quiz/{difficulty}",
            arguments = listOf(navArgument("difficulty") { type = NavType.StringType })
        ) { backStack ->
            val diffName = backStack.arguments?.getString("difficulty") ?: Difficulty.EASY.name
            val difficulty = Difficulty.valueOf(diffName)
            QuizScreen(
                difficulty = difficulty,
                onFinish = { score, correct, total, pool ->
                    prefs.addUnlockedChars(pool.map { it.romaji })
                    val isNew = score > prefs.getBestScore(difficulty)
                    if (isNew) prefs.setBestScore(difficulty, score)
                    navController.navigate("result/$score/$correct/$total/${difficulty.name}/$isNew") {
                        popUpTo("menu")
                    }
                }
            )
        }

        composable(
            "result/{score}/{correct}/{total}/{difficulty}/{isNew}",
            arguments = listOf(
                navArgument("score") { type = NavType.IntType },
                navArgument("correct") { type = NavType.IntType },
                navArgument("total") { type = NavType.IntType },
                navArgument("difficulty") { type = NavType.StringType },
                navArgument("isNew") { type = NavType.BoolType }
            )
        ) { backStack ->
            val args = backStack.arguments!!
            ResultScreen(
                score = args.getInt("score"),
                correct = args.getInt("correct"),
                total = args.getInt("total"),
                difficulty = Difficulty.valueOf(args.getString("difficulty")!!),
                isNewRecord = args.getBoolean("isNew"),
                onMenu = {
                    navController.navigate("menu") {
                        popUpTo("menu") { inclusive = true }
                    }
                },
                onRetry = {
                    navController.navigate("quiz/${args.getString("difficulty")}") {
                        popUpTo("menu")
                    }
                }
            )
        }

        composable("chart") {
            HiraganaChartScreen(
                unlockedRomajis = prefs.getUnlockedChars(),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
