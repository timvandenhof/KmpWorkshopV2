package org.workshop.data.history

import android.app.Application
import android.content.Context
import androidx.core.content.edit

object AppContext {
    private lateinit var application: Application

    fun setUp(context: Context) {
        application = context as Application
    }

    fun get(): Context {
        if (::application.isInitialized.not()) throw Exception("Application context isn't initialized")
        return application.applicationContext
    }
}

class AndroidSearchHistory(
    private val limit: Int,
    context: AppContext,
) : SearchHistory {
    private val prefs =
        context.get().getSharedPreferences("search_history_prefs", Context.MODE_PRIVATE)
    private val key = "stations"

    override fun add(stationCode: String) {
        val current = getAll().toMutableList()
        current.remove(stationCode)
        current.add(0, stationCode)

        val trimmed = current.take(limit)
        prefs.edit { putStringSet(key, trimmed.toSet()) }
    }

    override fun getAll(): List<String> {
        return prefs.getStringSet(key, emptySet())?.toList() ?: emptyList()
    }

    override fun clear() {
        prefs.edit { remove(key) }
    }
}

actual fun getSearchHistory(): SearchHistory {
    return AndroidSearchHistory(10, AppContext)
}
