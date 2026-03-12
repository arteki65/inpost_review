package dev.aptewicz.inpostreview.feature.packageslist.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.aptewicz.inpostreview.feature.packageslist.data.PackageData
import dev.aptewicz.inpostreview.feature.packageslist.respository.PackagesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed class PackagesListState {
    data class PackagesLoaded(
        val packages: List<PackageData> = emptyList()
    ) : PackagesListState()

    data class PackagesLoadingFailed(
        val errorMessage: String
    ) : PackagesListState()

    data object PackagesLoading : PackagesListState()
}

// @HiltViewModel
class PackagesListViewModel(
    private val repository: PackagesRepository
) : ViewModel() {
    private val _state = MutableStateFlow<PackagesListState>(PackagesListState.PackagesLoading)
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.update { PackagesListState.PackagesLoading }

            val result = repository.loadPackages()
            result.fold(
                onSuccess = { success -> _state.update { PackagesListState.PackagesLoaded(packages = success) } },
                onFailure = { _ -> _state.update { PackagesListState.PackagesLoadingFailed("Failed to load packages...") } }
            )
        }
    }
}
