package org.clerodri.bookr7

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform