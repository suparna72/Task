package com.example.githubexplorerapp.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class SearchResponse(
    val total_count: Int,
    val incomplete_results: Boolean,
    val items: List<RepositoryDto>
) : Parcelable

@Parcelize
data class RepositoryDto(
    val id: Long,
    val name: String,
    val full_name: String,
    val owner: OwnerDto,
    val description: String?,
    val stargazers_count: Int,
    val forks_count: Int,
    val language: String?
) : Parcelable

@Parcelize
data class OwnerDto(
    val login: String,
    val avatar_url: String
) : Parcelable