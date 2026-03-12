package dev.aptewicz.inpostreview.feature.greeting.service

import dev.aptewicz.inpostreview.library.random.RandomGenerator
import javax.inject.Inject
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

interface TravelService {
    fun travelDuration(): Duration

    fun travelToNextPlanet(): Int
}

class TravelServiceImpl
    @Inject
    constructor(
        private val randomGenerator: RandomGenerator
    ) : TravelService {
        override fun travelDuration(): Duration = randomGenerator.randomInt(10).seconds

        override fun travelToNextPlanet(): Int = randomGenerator.randomInt(1000)
    }
