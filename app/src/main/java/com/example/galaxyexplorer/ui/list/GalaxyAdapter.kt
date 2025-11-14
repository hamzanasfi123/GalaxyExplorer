package com.example.galaxyexplorer.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.galaxyexplorer.data.Galaxy
import com.example.galaxyexplorer.databinding.ItemGalaxyBinding

class GalaxyAdapter(
    private val items: List<Galaxy>,
    private val onClick: (Galaxy) -> Unit
) : RecyclerView.Adapter<GalaxyAdapter.GalaxyViewHolder>() {

    inner class GalaxyViewHolder(val binding: ItemGalaxyBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(galaxy: Galaxy) {
            binding.tvName.text = galaxy.name
            binding.tvSubtitle.text = galaxy.subtitle

            Glide.with(binding.imgThumb.context)
                .load(galaxy.imageUrl)
                .centerCrop()
                .into(binding.imgThumb)

            binding.root.setOnClickListener {
                onClick(galaxy)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GalaxyViewHolder {
        val binding = ItemGalaxyBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GalaxyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GalaxyViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}