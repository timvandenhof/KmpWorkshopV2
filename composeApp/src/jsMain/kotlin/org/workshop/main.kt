package org.workshop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.browser.window
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.Li
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.Ul
import org.jetbrains.compose.web.renderComposable
import org.workshop.data.http.ArrivalResponse
import org.workshop.data.http.getApi

val mainScope = MainScope()
val client = getApi()

fun main() {
    renderComposable(rootElementId = "ComposeTarget") {
        Div(attrs = { classes("content") }) {
            IntroText()
            SharedFunctionality()
        }
    }
}

@Composable
private fun IntroText() {
    H1 { Text("Welcome to the KMP Browser Example") }

    P {
        Text(
            "This page demonstrates Kotlin Multiplatform in the browser using DOM-based Compose Web. " +
                    "Notice how the UI runs directly in the browser, but it is NOT shared UI like CMP."
        )
    }

    Div(attrs = { classes("note") }) {
        Text("Note: This works only in the browser. Shared UI across platforms is not available here (yet!).")
    }

    H2 { Text("Key Points") }
    Ul {
        Li { Text("Runs purely in the browser with Kotlin/JS.") }
        Li { Text("You manipulate HTML elements and styles directly.") }
        Li { Text("Good for learning KMP concepts without needing shared UI.") }
    }

    Button(attrs = {
        onClick { window.location.href = "https://kotlinlang.org/docs/js-frameworks.html" }
    }) {
        Text("Read more")
    }
}

@Composable
private fun SharedFunctionality() {
    H1 { Text("Shared functionality: Train Arrivals") }
    P { Text("Despite being unable to reuse UI code. We can reuse API's and other logic!") }

    var arrivalsList: List<String> by remember { mutableStateOf(emptyList()) }

    Button(attrs = {
        onClick {
            mainScope.launch {
                try {
                    val arrivals: ArrivalResponse = client.getArrivals("Asd", 50)
                    arrivalsList = arrivals.payload.arrivals.map { arrival ->
                        "${arrival.name} from ${arrival.origin} at ${arrival.actualDateTime} (track ${arrival.actualTrack})"
                    }
                } catch (e: Exception) {
                    arrivalsList = listOf("Failed to load: ${e.message}")
                }
            }
        }
    }) {
        Text("Load Arrivals")
    }

    arrivalsList.forEach { line ->
        P { Text(line) }
    }
}
