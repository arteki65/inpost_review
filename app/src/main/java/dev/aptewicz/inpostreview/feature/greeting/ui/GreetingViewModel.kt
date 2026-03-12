package dev.aptewicz.inpostreview.feature.greeting.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.aptewicz.inpostreview.feature.greeting.service.GreetingService
import dev.aptewicz.inpostreview.feature.greeting.service.TravelService
import dev.aptewicz.inpostreview.feature.greeting.ui.action.GreetingAction
import dev.aptewicz.inpostreview.library.dispatcher.DispatchersProvider
import dev.aptewicz.inpostreview.library.log.LoggerService
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

data class GreetingState(
    val greeting: String = "",
    val planetNumber: Int = 1,
    val additionalMessage: String? = null,
    val isTravelling: Boolean = false
)

@HiltViewModel
class GreetingViewModel
    @Inject
    constructor(
        greetingService: GreetingService,
        private val travelService: TravelService,
        private val loggerService: LoggerService,
        private val dispatchersProvider: DispatchersProvider
    ) : ViewModel() {
        private var travelJob: Job? = null

        private val _state: MutableStateFlow<GreetingState> =
            MutableStateFlow(
                GreetingState(
                    greeting = greetingService.greet()
                )
            )
        val state get() = _state.asStateFlow()

        init {
            loggerService.hiltDebug("GreetingViewModel.init(), greetingsService -> $greetingService")
        }

        fun dispatchAction(action: GreetingAction) {
            when (action) {
                GreetingAction.StopTravelling -> stopTravelling()
                GreetingAction.StartTravelling -> startTravelling()
            }
        }

        fun startTravelling() {
            travelJob =
                viewModelScope.launch {
                    withContext(dispatchersProvider.default()) {
                        val firstTravelDuration = travelService.travelDuration()
                        loggerService.stateDebug("Going to update GreetingState with firstTravelDuration -> $firstTravelDuration")
                        _state.update {
                            it.copy(
                                isTravelling = true,
                                additionalMessage = "Next planet should be reached in $firstTravelDuration"
                            )
                        }
                        delay(firstTravelDuration)

                        while (isActive) {
                            val nextPlanet = travelService.travelToNextPlanet()
                            val nextPlanetTravelDuration = travelService.travelDuration()
                            loggerService.stateDebug(
                                "Going to update GreetingState with planetNumber -> $nextPlanet, nextPlanetTravelDuration -> $nextPlanetTravelDuration"
                            )
                            _state.update {
                                it.copy(
                                    planetNumber = nextPlanet,
                                    additionalMessage =
                                        "Trip from planet ${it.planetNumber} to $nextPlanet has ended!\n" +
                                            "Next planet should be reached in $nextPlanetTravelDuration",
                                    isTravelling = true
                                )
                            }
                            delay(nextPlanetTravelDuration)
                        }
                    }
                }
        }

        fun stopTravelling() {
            travelJob?.cancel()
            _state.update {
                it.copy(additionalMessage = "Travelling between planets has been stopped!", isTravelling = false)
            }

            loggerService.stateDebug("Travelling between planets has been stopped!")
        }
    }
