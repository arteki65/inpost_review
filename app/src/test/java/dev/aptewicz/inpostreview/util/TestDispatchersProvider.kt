package dev.aptewicz.inpostreview.util

import dev.aptewicz.inpostreview.library.dispatcher.DispatchersProvider
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher

@OptIn(ExperimentalCoroutinesApi::class)
class TestDispatchersProvider(
    private val testDispatcher: TestDispatcher = UnconfinedTestDispatcher()
) : DispatchersProvider {
    override fun main(): CoroutineDispatcher = testDispatcher

    override fun default(): CoroutineDispatcher = testDispatcher

    override fun io(): CoroutineDispatcher = testDispatcher
}
