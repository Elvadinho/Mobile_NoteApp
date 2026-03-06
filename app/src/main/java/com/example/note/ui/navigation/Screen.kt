package com.example.note.ui.navigation

sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object SignUp : Screen("signup")
    data object NoteList : Screen("note_list")
    data object NoteEditor : Screen("note_editor/{noteId}") {
        fun createRoute(noteId: Long = -1L) = "note_editor/$noteId"
    }
    data object CategoryManager : Screen("category_manager")
    data object Search : Screen("search")
    data object Settings : Screen("settings")
}
