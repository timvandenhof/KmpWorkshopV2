package org.workshop.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.workshop.data.http.NsApi
import org.workshop.data.http.getApi
import org.workshop.ui.arrivals.ArrivalsUi
import org.workshop.ui.arrivals.toUi

sealed class OverviewViewState {
    object Idle : OverviewViewState()
    object Loading : OverviewViewState()
    data class Arrivals(val arrivalsUi: ArrivalsUi) : OverviewViewState()
    data class Error(val message: String) : OverviewViewState()
}

class OverviewViewModel : ViewModel() {
    private val _state = MutableStateFlow<OverviewViewState>(OverviewViewState.Idle)
    val state = _state.asStateFlow()
    private val api: NsApi = getApi()

    fun searchArrivals(stationsCode: String) {
        viewModelScope.launch {
            _state.emit(OverviewViewState.Loading)
            try {
                val result = api.getArrivals(stationsCode, 30)
                val arrivalsUi = result.toUi()
                _state.emit(OverviewViewState.Arrivals(arrivalsUi))
            } catch (e: Exception) {
                _state.emit(OverviewViewState.Error("Failed to load: ${e.message}"))
            }
        }
    }
}
