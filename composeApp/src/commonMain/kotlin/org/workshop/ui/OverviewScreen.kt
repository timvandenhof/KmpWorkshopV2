package org.workshop.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.workshop.ui.arrivals.ArrivalsView
import org.workshop.ui.arrivals.SearchArrivals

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
    }
}

@Composable
private fun ErrorView(state: OverviewViewState.Error) {
    Text(
        "Error: ${state.message}",
        color = MaterialTheme.colorScheme.error
    )
}
