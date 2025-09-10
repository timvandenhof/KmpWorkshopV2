package org.workshop.ui.arrivals

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import org.workshop.data.history.SearchHistory
import org.workshop.data.history.getSearchHistory
import org.workshop.ui.OverviewViewState

@Composable
fun SearchArrivals(onSearchArrivals: (String) -> Unit) {
    val history = remember { getSearchHistory() }
    var query by remember { mutableStateOf("") }
    val (allHistory, setAllHistory) = remember { mutableStateOf(history.getAll()) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Search station (e.g. asd)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (query.isNotBlank()) {
                    history.add(query)
                    setAllHistory(history.getAll())
                    onSearchArrivals(query)
                    query = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search")
        }

        if (allHistory.isNotEmpty()) {
            History(
                allHistory = allHistory,
                history = history,
                setAllHistory = setAllHistory,
                onSearchArrivals = onSearchArrivals
            )
        }
    }
}

@Composable
fun ArrivalsView(state: OverviewViewState.Arrivals) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(state.arrivalsUi.arrivals) { arrival ->
            ArrivalCard(arrival)
        }
    }
}

@Composable
private fun History(
    allHistory: List<String>,
    history: SearchHistory,
    setAllHistory: (List<String>) -> Unit,
    onSearchArrivals: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Recent searches:", style = MaterialTheme.typography.titleSmall)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(allHistory.size) { index ->
                val station = allHistory[index]
                AssistChip(
                    onClick = {
                        history.add(station)
                        setAllHistory(history.getAll())
                        onSearchArrivals(station)
                    },
                    label = { Text(station.uppercase()) }
                )
            }
        }
        TextButton(onClick = {
            history.clear()
            setAllHistory(emptyList())
        }) {
            Text("Clear history")
        }
    }
}


@Composable
private fun ArrivalCard(arrival: ArrivalUi) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (arrival.cancelled) MaterialTheme.colorScheme.errorContainer
            else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "${arrival.name} (${arrival.trainCategory})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "From: ${arrival.origin}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Status: ${if (arrival.cancelled) "Cancelled" else arrival.arrivalStatus}",
                color = if (arrival.cancelled) MaterialTheme.colorScheme.error
                else MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(Modifier.height(8.dp))
            ArrivalTimes(arrival)
            Spacer(Modifier.height(8.dp))
            Track(arrival)
            Spacer(Modifier.height(8.dp))
            if (arrival.messages.isNotEmpty()) {
                Messages(arrival)
            }
        }
    }
}

@Composable
private fun ArrivalTimes(arrival: ArrivalUi) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Column {
            Text("Planned", style = MaterialTheme.typography.labelSmall)
            Text(arrival.plannedTime.time.toString(), style = MaterialTheme.typography.bodyMedium)
        }
        Column {
            Text("Actual", style = MaterialTheme.typography.labelSmall)
            Text(arrival.actualTime.time.toString(), style = MaterialTheme.typography.bodyMedium)
        }
        if (arrival.delayMinutes != 0L) {
            Column {
                Text("", style = MaterialTheme.typography.labelSmall) //dont ask
                Text(
                    text = "+${arrival.delayMinutes} min",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun Track(arrival: ArrivalUi) {
    if (arrival.plannedTrack != null || arrival.actualTrack != null) {
        val annotatedText = buildAnnotatedString {
            if (arrival.plannedTrack != null &&
                arrival.actualTrack != null &&
                arrival.plannedTrack != arrival.actualTrack
            ) {
                append("Track: ")

                withStyle(style = SpanStyle(color = Color.Red)) {
                    append(arrival.plannedTrack)
                }

                append(" -> ")
                append(arrival.actualTrack)
            } else {
                append("Track: ${arrival.actualTrack ?: arrival.plannedTrack}")
            }
        }

        Text(
            text = annotatedText,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun Messages(arrival: ArrivalUi) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        arrival.messages.forEach { msg ->
            AssistChip(
                onClick = {},
                label = { Text(msg.message) },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = if (msg.style == "warning")
                        MaterialTheme.colorScheme.errorContainer
                    else MaterialTheme.colorScheme.secondaryContainer
                )
            )
        }
    }
}
