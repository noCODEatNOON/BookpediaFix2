package com.asdf.bookpediafix

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform