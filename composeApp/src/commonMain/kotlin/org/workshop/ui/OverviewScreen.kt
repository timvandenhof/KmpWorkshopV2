package org.workshop.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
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
            is OverviewViewState.Idle -> {}
            is OverviewViewState.Loading -> CircularProgressIndicator()
            is OverviewViewState.Arrivals -> {
                TODO()
            }

            is OverviewViewState.Error -> {
                TODO()
            }
        }
    }
}

