package dev.aptewicz.inpostreview.library.dispatcher

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject

interface DispatchersProvider {
    fun main(): CoroutineDispatcher

    fun default(): CoroutineDispatcher

    fun io(): CoroutineDispatcher
}

class DispatchersProviderImpl
    @Inject
    constructor() : DispatchersProvider {
        override fun main(): CoroutineDispatcher = Dispatchers.Main

        override fun default(): CoroutineDispatcher = Dispatchers.Default

        override fun io(): CoroutineDispatcher = Dispatchers.IO
    }

@Module
@InstallIn(SingletonComponent::class)
abstract class DispatchersProviderModule {
    @Binds
    abstract fun bindDispatchersProvider(dispatchersProviderImpl: DispatchersProviderImpl): DispatchersProvider
}
