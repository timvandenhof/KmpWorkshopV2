package org.workshop.data.history

interface SearchHistory {
    fun add(stationCode: String)
    fun getAll(): List<String>
    fun clear()
}

expect fun getSearchHistory() : SearchHistory
