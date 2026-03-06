package com.example.note

import android.app.Application
import com.example.note.data.NoteDatabase
import com.example.note.data.PreferencesManager

class NoteApplication : Application() {
    val database by lazy { NoteDatabase.getDatabase(this) }
    val preferencesManager by lazy { PreferencesManager(this) }
}
