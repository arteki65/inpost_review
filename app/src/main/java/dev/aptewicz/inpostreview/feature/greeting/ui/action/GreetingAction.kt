package dev.aptewicz.inpostreview.feature.greeting.ui.action

sealed class GreetingAction {
    data object StartTravelling : GreetingAction()

    data object StopTravelling : GreetingAction()
}
