package org.workshop.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.workshop.data.http.PlatformInformationResponse
import org.workshop.data.http.getApi
import org.workshop.ui.arrivals.ArrivalsView
import org.workshop.ui.arrivals.SearchArrivals
import org.workshop.ui.platformboard.PlatformBoard
import org.workshop.ui.platformboard.toBoardItems

@Composable
fun OverviewScreen(
    state: OverviewViewState,
    onSearchArrivals: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        SearchArrivals(onSearchArrivals)
        when (state) {
            is OverviewViewState.Idle -> {}
            is OverviewViewState.Loading -> CircularProgressIndicator()
            is OverviewViewState.Arrivals -> ArrivalsView(state)
            is OverviewViewState.Error -> ErrorView(state)
        }

//        Spacer(modifier = Modifier.height(4.dp))
//        TestExample()
    }
}

@Composable
private fun ErrorView(state: OverviewViewState.Error) {
    Text(
        "Error: ${state.message}",
        color = MaterialTheme.colorScheme.error
    )
}

@Composable
private fun TestExample() {
    //verplaats dit naar een viewmodel en maak een leuk schermpje!
    val (state, setState) = remember { mutableStateOf<PlatformInformationResponse?>(null) }

    LaunchedEffect(Unit) {
        launch { setState(getApi().getPlatforminformation("ehv", "5a")) }
    }

    if (state != null) {
        PlatformBoard(state.toBoardItems())
    }
}
