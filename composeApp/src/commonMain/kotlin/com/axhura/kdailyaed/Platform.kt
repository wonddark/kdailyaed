package com.axhura.kdailyaed

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform