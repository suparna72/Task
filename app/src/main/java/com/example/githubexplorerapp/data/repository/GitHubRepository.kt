package com.example.githubexplorerapp.data.repository

import com.example.githubexplorerapp.data.api.GitHubApiService
import com.example.githubexplorerapp.data.local.FavoriteDao
import com.example.githubexplorerapp.data.local.FavoriteEntity
import com.example.githubexplorerapp.model.RepositoryDto
import com.example.githubexplorerapp.util.NetworkResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GitHubRepository @Inject constructor(
    private val api: GitHubApiService,
    private val favoriteDao: FavoriteDao
) {

    suspend fun searchRepositories(query: String) =
        try {
            val response = api.searchRepositories(query)
            if (response.isSuccessful) {
                NetworkResult.Success(response.body())
            } else {
                NetworkResult.Error("Error: ${response.code()} ${response.message()}")
            }
        } catch (e: Exception) {
            NetworkResult.Error("Exception: ${e.localizedMessage}")
        }

    // Favorites
    fun getFavorites(): Flow<List<FavoriteEntity>> = favoriteDao.getAllFavorites()

    suspend fun addFavorite(repo: RepositoryDto) {
        favoriteDao.insert(
            FavoriteEntity(
                repoId = repo.id,
                name = repo.name,
                ownerName = repo.owner.login,
                ownerAvatarUrl = repo.owner.avatar_url,
                description = repo.description,
                stars = repo.stargazers_count,
                forks = repo.forks_count,
                language = repo.language
            )
        )
    }

    suspend fun removeFavorite(repo: RepositoryDto) {
        favoriteDao.delete(
            FavoriteEntity(
                repoId = repo.id,
                name = repo.name,
                ownerName = repo.owner.login,
                ownerAvatarUrl = repo.owner.avatar_url,
                description = repo.description,
                stars = repo.stargazers_count,
                forks = repo.forks_count,
                language = repo.language
            )
        )
    }

    suspend fun isFavorite(id: Long) = favoriteDao.isFavorite(id)
}