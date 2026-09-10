package com.example.myapplication

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.ui.PostsViewModel
import com.example.myapplication.ui.ThemeViewModel

class AppViewModelFactory(private val context: Context) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = AppDatabase.get(context)
        @Suppress("UNCHECKED_CAST")
        return when {
            modelClass.isAssignableFrom(PostsViewModel::class.java) ->
                PostsViewModel(PostRepository(db.postDao())) as T
            modelClass.isAssignableFrom(ThemeViewModel::class.java) ->
                ThemeViewModel(ThemeRepository(context)) as T
            else -> throw IllegalArgumentException("Unknown ViewModel")
        }
    }
}
