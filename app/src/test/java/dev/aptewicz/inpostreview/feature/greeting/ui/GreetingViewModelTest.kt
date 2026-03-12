@file:OptIn(ExperimentalCoroutinesApi::class)

package dev.aptewicz.inpostreview.feature.greeting.ui

import dev.aptewicz.inpostreview.feature.greeting.service.GreetingService
import dev.aptewicz.inpostreview.feature.greeting.service.TravelService
import dev.aptewicz.inpostreview.util.TestDispatchersProvider
import dev.aptewicz.inpostreview.util.recordStateEmissions
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Test
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.seconds

class GreetingViewModelTest {
    private val greetingService: GreetingService = mockk(relaxed = true)
    private val travelService: TravelService = mockk(relaxed = true)
    private val initGreeting = "Test greeting!"
    private lateinit var viewModel: GreetingViewModel

    @BeforeTest
    fun setupTest() {
        every { greetingService.greet() } returns initGreeting
        viewModel =
            GreetingViewModel(
                greetingService = greetingService,
                travelService = travelService,
                loggerService = mockk(relaxed = true),
                dispatchersProvider = TestDispatchersProvider()
            )
    }

    @AfterTest
    fun cleanUp() {
        Dispatchers.resetMain()
    }

    @Test
    fun verifyStateWasInitialized() =
        runTest {
            val state = viewModel.state.value
            assertEquals(initGreeting, state.greeting)
            assertEquals(1, state.planetNumber)
            assertFalse(state.isTravelling)
        }

    @Test
    fun verifyTravellingWasStarted() =
        runTest {
            Dispatchers.setMain(UnconfinedTestDispatcher())
            every { travelService.travelDuration() } returns 1.seconds

            viewModel.startTravelling()

            assertTrue(viewModel.state.value.isTravelling)
        }

    @Test
    fun verifyTravellingWasStopped() =
        runTest {
            Dispatchers.setMain(UnconfinedTestDispatcher())
            every { travelService.travelDuration() } returns 1.seconds

            viewModel.startTravelling()

            assertTrue(viewModel.state.value.isTravelling)

            viewModel.stopTravelling()

            assertFalse(viewModel.state.value.isTravelling)
        }

    @Test
    fun verifyCorrectTravelBehaviour() =
        runTest {
            // given
            val testDispatcher = StandardTestDispatcher(testScheduler)
            Dispatchers.setMain(testDispatcher)
            viewModel =
                GreetingViewModel(
                    greetingService = greetingService,
                    travelService = travelService,
                    loggerService = mockk(relaxed = true),
                    dispatchersProvider = TestDispatchersProvider(testDispatcher)
                )

            every { travelService.travelDuration() } returns 1.seconds
            var nextPlanet = 10
            // first trip from planet 1 to 10, then +1
            every { travelService.travelToNextPlanet() } answers { nextPlanet++ }

            val stateList = mutableListOf<GreetingState>()
            val job =
                recordStateEmissions(viewModel.state) {
                    stateList.add(it)
                }

            // when
            viewModel.startTravelling()

            advanceTimeBy(5.seconds)
            runCurrent()

            // then
            val state = viewModel.state.value
            // init 1 + 5 travels from 10 to 14
            assertEquals(14, state.planetNumber)
            assertTrue(state.isTravelling)
            // 7 - init, 6 travels in 0..5 seconds
            assertEquals(7, stateList.size)

            viewModel.stopTravelling()
            assertFalse(viewModel.state.value.isTravelling)
            job.cancel()
        }
}
