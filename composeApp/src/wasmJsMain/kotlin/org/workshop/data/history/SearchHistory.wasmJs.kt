package org.workshop.data.history

import kotlinx.browser.localStorage

class WasmSearchHistory(private val limit: Int) : SearchHistory {
    private val key = "stations"

    override fun add(stationCode: String) {
        val current = getAll().toMutableList()
        current.remove(stationCode)
        current.add(0, stationCode)

        val trimmed = current.take(limit)
        localStorage.setItem(key, trimmed.joinToString(","))
    }

    override fun getAll(): List<String> {
        return localStorage.getItem(key)
            ?.split(",")
            ?.filter { it.isNotBlank() }
            ?: emptyList()
    }

    override fun clear() {
        localStorage.removeItem(key)
    }
}

actual fun getSearchHistory(): SearchHistory = WasmSearchHistory(10)
