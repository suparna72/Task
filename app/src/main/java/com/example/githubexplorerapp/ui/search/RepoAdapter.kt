package com.example.githubexplorerapp.ui.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.githubexplorerapp.databinding.ItemRepoBinding
import com.example.githubexplorerapp.model.RepositoryDto

class RepoAdapter(
    private val onClick: (RepositoryDto) -> Unit
) : RecyclerView.Adapter<RepoAdapter.RepoViewHolder>() {

    private val items = mutableListOf<RepositoryDto>()

    fun setItems(newItems: List<RepositoryDto>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    inner class RepoViewHolder(private val binding: ItemRepoBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(repo: RepositoryDto) {
            binding.tvRepoName.text = repo.name
            binding.tvOwner.text = repo.owner.login
            binding.tvStars.text = repo.stargazers_count.toString()
            binding.ivOwner.load(repo.owner.avatar_url)
            binding.root.setOnClickListener { onClick(repo) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RepoViewHolder {
        val binding = ItemRepoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RepoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RepoViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size
}