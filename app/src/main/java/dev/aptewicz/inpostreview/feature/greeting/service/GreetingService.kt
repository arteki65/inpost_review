package dev.aptewicz.inpostreview.feature.greeting.service

import javax.inject.Inject

interface GreetingService {
    fun greet(): String
}

class GreetingServiceImpl
    @Inject
    constructor() : GreetingService {
        override fun greet(): String = "Hello from Android Galaxy!"
    }
