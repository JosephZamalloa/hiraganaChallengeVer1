package com.japaneasy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.japaneasy.data.UserPreferences
import com.japaneasy.navigation.NavGraph
import com.japaneasy.ui.theme.JapanEasyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val prefs = UserPreferences(this)
        setContent {
            JapanEasyTheme {
                NavGraph(prefs = prefs)
            }
        }
    }
}
