package com.example.githubexplorerapp.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubexplorerapp.data.repository.GitHubRepository
import com.example.githubexplorerapp.model.RepositoryDto
import com.example.githubexplorerapp.util.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(private val repository: GitHubRepository) : ViewModel() {

    /*private val _searchResult = MutableStateFlow<NetworkResult<List<RepositoryDto>>>(NetworkResult.Loading())
    val searchResult: StateFlow<NetworkResult<List<RepositoryDto>>> = _searchResult

    private var searchJob: Job? = null*/

    private val _searchResult = MutableStateFlow<NetworkResult<List<RepositoryDto>>>(NetworkResult.Success(emptyList()))
    val searchResult: StateFlow<NetworkResult<List<RepositoryDto>>> = _searchResult.asStateFlow()

    private var searchJob: Job? = null

    /*fun searchRepos(query: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(200) // debounce
            if (query.isBlank()) return@launch
            _searchResult.value = NetworkResult.Loading()
            when (val result = repository.searchRepositories(query)) {
                is NetworkResult.Success -> _searchResult.value = NetworkResult.Success(result.data?.items)
                is NetworkResult.Error -> _searchResult.value = NetworkResult.Error(result.message ?: "Unknown error")
                else -> {}
            }
        }
    }
}*/
    fun searchRepos(query: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300) // debounce to avoid multiple API calls
            if (query.isBlank()) {
                // Clear results if query is empty
                _searchResult.value = NetworkResult.Success(emptyList())
                return@launch
            }

            _searchResult.value = NetworkResult.Loading(_searchResult.value.data) // keep previous data while loading

            val result = repository.searchRepositories(query)
            when (result) {
                is NetworkResult.Success -> _searchResult.value = NetworkResult.Success(result.data?.items)
                is NetworkResult.Error -> _searchResult.value = NetworkResult.Error(result.message ?: "Unknown error", _searchResult.value.data)
                else -> {}
            }
        }
    }
}