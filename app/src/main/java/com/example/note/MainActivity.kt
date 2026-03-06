package com.example.note

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.rememberNavController
import com.example.note.ui.navigation.NoteNavGraph
import com.example.note.ui.navigation.Screen
import com.example.note.ui.theme.NoteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val app = applicationContext as NoteApplication

        setContent {
            val isDarkMode by app.preferencesManager.isDarkMode.collectAsState(initial = false)
            val loggedInUserId by app.preferencesManager.loggedInUserId.collectAsState(initial = null)
            val navController = rememberNavController()

            NoteTheme(darkTheme = isDarkMode) {
                val startDestination = if (loggedInUserId != null) {
                    Screen.NoteList.route
                } else {
                    Screen.Login.route
                }

                NoteNavGraph(
                    navController = navController,
                    startDestination = startDestination,
                    userId = loggedInUserId ?: -1L
                )
            }
        }
    }
}