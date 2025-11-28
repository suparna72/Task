package com.example.githubexplorerapp.ui.detail

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.asLiveData
import coil.load
import com.example.githubexplorerapp.databinding.ActivityDetailBinding
import com.example.githubexplorerapp.model.RepositoryDto
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val viewModel: DetailViewModel by viewModels()

    private lateinit var repo: RepositoryDto

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Toolbar Back Button
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        repo = intent.getParcelableExtra("repo")!!

        setupUI()
        observeFavoriteState()
    }

    private fun setupUI() {
        binding.ivAvatar.load(repo.owner.avatar_url)
        binding.tvRepoName.text = repo.name
        binding.tvOwner.text = repo.owner.login
        binding.tvDescription.text = repo.description ?: "No Description"
        binding.tvStars.text = repo.stargazers_count.toString()
        binding.tvForks.text = repo.forks_count.toString()
        binding.tvLanguage.text = repo.language ?: "N/A"

        viewModel.checkFavorite(repo.id)

        binding.btnFavorite.setOnClickListener {
            viewModel.toggleFavorite(repo)
        }
    }

    private fun observeFavoriteState() {
        viewModel.favoriteState.asLiveData().observe(this) { isFav ->
            if (isFav) {
                binding.btnFavorite.text = "Remove from Favorites"
            } else {
                binding.btnFavorite.text = "Add to Favorites"
            }
        }
    }
}