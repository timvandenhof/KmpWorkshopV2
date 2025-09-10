package org.workshop.data.history

import platform.Foundation.NSUserDefaults

class IosSearchHistory(private val limit: Int) : SearchHistory {
    private val defaults = NSUserDefaults.standardUserDefaults()
    private val key = "stations"

    override fun add(stationCode: String) {
        val current = getAll().toMutableList()
        current.remove(stationCode)
        current.add(0, stationCode)

        val trimmed = current.take(limit)
        defaults.setObject(trimmed.joinToString(","), forKey = key)
    }

    override fun getAll(): List<String> {
        return (defaults.stringForKey(key))
            ?.split(",")
            ?.filter { it.isNotBlank() }
            ?: emptyList()
    }

    override fun clear() {
        defaults.removeObjectForKey(key)
    }
}

actual fun getSearchHistory(): SearchHistory = IosSearchHistory(10)