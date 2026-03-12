package dev.aptewicz.inpostreview.library.random

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Inject
import kotlin.random.Random

interface RandomGenerator {
    fun randomInt(max: Int): Int
}

class RandomGeneratorImpl
    @Inject
    constructor() : RandomGenerator {
        override fun randomInt(max: Int) = Random.nextInt(max)
    }

@Module
@InstallIn(SingletonComponent::class)
abstract class RandomGeneratorModule {
    @Binds
    abstract fun bindRandomGenerator(randomGeneratorImpl: RandomGeneratorImpl): RandomGenerator
}
