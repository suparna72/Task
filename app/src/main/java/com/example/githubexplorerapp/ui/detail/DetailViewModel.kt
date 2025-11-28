package com.example.githubexplorerapp.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubexplorerapp.data.repository.GitHubRepository
import com.example.githubexplorerapp.model.RepositoryDto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: GitHubRepository
) : ViewModel() {

    private val _favoriteState = MutableStateFlow(false)
    val favoriteState: StateFlow<Boolean> = _favoriteState

    fun checkFavorite(repoId: Long) {
        viewModelScope.launch {
            _favoriteState.value = repository.isFavorite(repoId)
        }
    }

    fun toggleFavorite(repo: RepositoryDto) {
        viewModelScope.launch {
            if (_favoriteState.value) {
                repository.removeFavorite(repo)
                _favoriteState.value = false
            } else {
                repository.addFavorite(repo)
                _favoriteState.value = true
            }
        }
    }
}