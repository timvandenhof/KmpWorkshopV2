package org.workshop.data.history

import java.util.prefs.Preferences

class JvmSearchHistory(private val limit: Int) : SearchHistory {
    private val prefs = Preferences.userRoot().node(this::class.java.name)
    private val key = "stations"

    override fun add(stationCode: String) {
        val current = getAll().toMutableList()
        current.remove(stationCode)
        current.add(0, stationCode)

        val trimmed = current.take(limit)
        prefs.put(key, trimmed.joinToString(","))
    }

    override fun getAll(): List<String> {
        return prefs.get(key, "")
            .split(",")
            .filter { it.isNotBlank() }
    }

    override fun clear() {
        prefs.remove(key)
    }
}

actual fun getSearchHistory(): SearchHistory = JvmSearchHistory(10)