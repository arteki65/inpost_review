package dev.aptewicz.inpostreview.feature.greeting.ui.screen

import dev.aptewicz.inpostreview.feature.greeting.ui.GREETING_SCREEN_CONTENT_TEST_TAG
import dev.aptewicz.inpostreview.feature.greeting.ui.GREETING_TEXT_TEST_TAG
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode

class GreetingTestScreen :
    ComposeScreen<GreetingTestScreen>(
        viewBuilderAction = {
            hasTestTag(GREETING_SCREEN_CONTENT_TEST_TAG)
        }
    ) {
    val greetingText: KNode = KNode(semanticsProvider) { hasTestTag(GREETING_TEXT_TEST_TAG) }
}
