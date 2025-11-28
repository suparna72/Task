package com.example.githubexplorerapp.ui.favorites

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.githubexplorerapp.data.local.FavoriteEntity
import com.example.githubexplorerapp.databinding.ItemFavoriteBinding


class FavoritesAdapter : RecyclerView.Adapter<FavoritesAdapter.FavViewHolder>() {

    private val items = mutableListOf<FavoriteEntity>()

    fun setItems(list: List<FavoriteEntity>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    inner class FavViewHolder(private val binding: ItemFavoriteBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FavoriteEntity) {
            binding.ivAvatar.load(item.ownerAvatarUrl)
            binding.tvRepoName.text = item.name
            binding.tvOwner.text = item.ownerName
            binding.tvStars.text = item.stars.toString()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavViewHolder {
        val binding = ItemFavoriteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FavViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size
}