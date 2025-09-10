package org.workshop.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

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
        when (state) {
            is OverviewViewState.Idle -> {
                // Ga zoeken als er nog geen resultaten zijn
                onSearchArrivals("apd")
            }
            is OverviewViewState.Loading -> CircularProgressIndicator()
            is OverviewViewState.Arrivals -> {
                state.arrivalsUi.arrivals.forEach { Text(it.name) }

            }

            is OverviewViewState.Error -> {
                TODO()
            }
        }
    }
}

