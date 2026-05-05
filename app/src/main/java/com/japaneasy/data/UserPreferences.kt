package com.japaneasy.data

import android.content.Context
import android.content.SharedPreferences

class UserPreferences(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("japaneasy_prefs", Context.MODE_PRIVATE)

    var username: String
        get() = prefs.getString("username", "") ?: ""
        set(v) = prefs.edit().putString("username", v).apply()

    var bestScoreEasy: Int
        get() = prefs.getInt("best_easy", 0)
        set(v) = prefs.edit().putInt("best_easy", v).apply()

    var bestScoreMedium: Int
        get() = prefs.getInt("best_medium", 0)
        set(v) = prefs.edit().putInt("best_medium", v).apply()

    var bestScoreHard: Int
        get() = prefs.getInt("best_hard", 0)
        set(v) = prefs.edit().putInt("best_hard", v).apply()

    fun getBestScore(difficulty: Difficulty): Int = when (difficulty) {
        Difficulty.EASY -> bestScoreEasy
        Difficulty.MEDIUM -> bestScoreMedium
        Difficulty.HARD -> bestScoreHard
    }

    fun setBestScore(difficulty: Difficulty, score: Int) {
        when (difficulty) {
            Difficulty.EASY -> bestScoreEasy = score
            Difficulty.MEDIUM -> bestScoreMedium = score
            Difficulty.HARD -> bestScoreHard = score
        }
    }

    fun getUnlockedChars(): Set<String> = prefs.getStringSet("unlocked", emptySet()) ?: emptySet()

    fun addUnlockedChars(romajis: Collection<String>) {
        val current = getUnlockedChars().toMutableSet()
        current.addAll(romajis)
        prefs.edit().putStringSet("unlocked", current).apply()
    }

    fun isFirstLaunch(): Boolean = username.isEmpty()
}
