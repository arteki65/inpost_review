package dev.aptewicz.inpostreview.feature.packageslist.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.aptewicz.inpostreview.feature.packageslist.data.PackageData
import dev.aptewicz.inpostreview.ui.theme.InpostReviewTheme

@Composable
fun PackagesListScreen() {
    val viewModel: PackagesListViewModel = viewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    PackagesList(state)
}

@Composable
private fun PackagesList(state: PackagesListState) {
    InpostReviewTheme {
        Scaffold { paddingValues ->
            when (state) {
                is PackagesListState.PackagesLoaded -> {
                    PackagesListContent(paddingValues, state)
                }

                PackagesListState.PackagesLoading -> {
                    CircularProgressIndicator()
                }

                is PackagesListState.PackagesLoadingFailed -> {
                    Text(
                        text = state.errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
private fun PackagesListContent(
    paddingValues: PaddingValues,
    state: PackagesListState.PackagesLoaded
) {
    LazyColumn(Modifier.padding(paddingValues)) {
        items(items = state.packages, key = { it.id }) { packageData ->
            Column {
                Text(text = "id of package ${packageData.id}")
                Spacer(Modifier.height(8.dp))
                Text(text = "name of package ${packageData.name}")
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun PackagesListPreview() {
    PackagesList(
        PackagesListState.PackagesLoaded(
            packages =
                listOf(
                    PackageData(1L, "1 package"),
                    PackageData(2L, "2 package"),
                    PackageData(3L, "3 package")
                )
        )
    )
}
