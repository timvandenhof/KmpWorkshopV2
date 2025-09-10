package org.workshop

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
