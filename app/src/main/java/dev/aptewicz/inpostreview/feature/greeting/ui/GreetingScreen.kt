package dev.aptewicz.inpostreview.feature.greeting.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.aptewicz.inpostreview.feature.greeting.ui.action.GreetingAction
import dev.aptewicz.inpostreview.ui.theme.InpostReviewTheme

const val GREETING_SCREEN_CONTENT_TEST_TAG = "GREETING_SCREEN_CONTENT_TEST_TAG"
const val GREETING_TEXT_TEST_TAG = "GREETING_TEXT_TEST_TAG"

@Composable
fun GreetingScreen() {
    val viewModel: GreetingViewModel = viewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackBarHostState = remember { SnackbarHostState() }

    InpostReviewTheme {
        Content(
            state = state,
            snackBarHostState = snackBarHostState,
            dispatchAction = viewModel::dispatchAction
        )
    }

    LaunchedEffect(state.additionalMessage) {
        state.additionalMessage?.let {
            snackBarHostState.showSnackbar(
                message = it,
                withDismissAction = true,
                duration = SnackbarDuration.Indefinite
            )
        }
    }
}

@Composable
private fun Content(
    state: GreetingState,
    snackBarHostState: SnackbarHostState,
    dispatchAction: (GreetingAction) -> Unit = {}
) {
    Scaffold(
        modifier =
            Modifier
                .testTag(GREETING_SCREEN_CONTENT_TEST_TAG)
                .fillMaxSize(),
        snackbarHost = {
            SnackbarHost(snackBarHostState)
        },
        bottomBar = {
            TravellingButton(
                dispatchAction = dispatchAction,
                isTravelling = state.isTravelling
            )
        }
    ) { innerPadding ->
        Greeting(
            greeting = state.greeting,
            planetNumber = state.planetNumber,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
private fun Greeting(
    greeting: String,
    planetNumber: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = greeting,
            modifier =
                Modifier
                    .testTag(GREETING_TEXT_TEST_TAG)
                    .fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = "Greetings form planet $planetNumber",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
private fun TravellingButton(
    isTravelling: Boolean,
    dispatchAction: (GreetingAction) -> Unit
) {
    Button(
        modifier =
            Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp),
        onClick = {
            if (isTravelling) {
                dispatchAction(GreetingAction.StopTravelling)
            } else {
                dispatchAction(GreetingAction.StartTravelling)
            }
        }
    ) {
        Text(if (isTravelling) "Stop travelling" else "Start travelling")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Content(
        state =
            GreetingState(
                greeting = "Hello from Android!",
                planetNumber = 12
            ),
        snackBarHostState = remember { SnackbarHostState() }
    )
}
