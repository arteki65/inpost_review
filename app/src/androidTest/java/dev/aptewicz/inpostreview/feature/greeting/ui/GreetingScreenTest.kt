package dev.aptewicz.inpostreview.feature.greeting.ui

import android.app.Activity
import android.content.Intent
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.core.app.launchActivity
import dev.aptewicz.inpostreview.MainActivity
import dev.aptewicz.inpostreview.feature.greeting.ui.screen.GreetingTestScreen
import io.github.kakaocup.compose.node.element.ComposeScreen.Companion.onComposeScreen
import io.github.kakaocup.compose.rule.KakaoComposeTestRule
import org.junit.Rule
import org.junit.Test

class GreetingScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @get:Rule
    val kakaoComposeTestRule =
        KakaoComposeTestRule(
            semanticsProvider = composeTestRule
        )

    private lateinit var scenario: ActivityScenario<Activity>

    @Test
    fun verifyGreetingContentIsDisplayed() {
        scenario =
            launchActivity(
                Intent(ApplicationProvider.getApplicationContext(), MainActivity::class.java)
            )

        onComposeScreen<GreetingTestScreen> {
            assertIsDisplayed()

            greetingText {
                assertIsDisplayed()
                assertTextContains("Hello from Android Galaxy!")
            }
        }
    }
}
