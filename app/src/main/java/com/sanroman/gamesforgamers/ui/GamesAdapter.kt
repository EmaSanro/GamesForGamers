package com.sanroman.gamesforgamers.ui

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sanroman.gamesforgamers.R
import com.sanroman.gamesforgamers.databinding.GameCardBinding
import com.sanroman.gamesforgamers.databinding.HeaderWelcomeBinding
import com.sanroman.gamesforgamers.ddl.models.Game

class GamesAdapter(
    private val games : List<Game>,
    private val onFilterClick : () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val TYPE_HEADER = 0
    private val TYPE_ITEM = 1

    override fun getItemViewType(position: Int): Int {
        return if(position == 0) TYPE_HEADER else TYPE_ITEM
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if(viewType == TYPE_HEADER) {
            val layout = LayoutInflater.from(parent.context)
            val binding = HeaderWelcomeBinding.inflate(layout, parent, false)
            HeaderViewHolder(binding)
        } else {
            val layout = LayoutInflater.from(parent.context)
            val binding = GameCardBinding.inflate(layout, parent, false)
            GameViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is HeaderViewHolder) {
            holder.bind(onFilterClick)
        } else if (holder is GameViewHolder) {
            val realPos = position - 1
            val game = games[realPos]
            holder.bind(game)
        }

    }

    override fun getItemCount(): Int {
        return games.size + 1
    }


    class HeaderViewHolder(private val binding: HeaderWelcomeBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(onFilterClick: () -> Unit) {
            binding.filterButton.setOnClickListener {
                onFilterClick()
            }
        }
    }


    class GameViewHolder(
        private val binding: GameCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(creator: Game) {
            binding.gameName.text = creator.name

            Glide.with(itemView.context).
                load(creator.image)
                .placeholder(R.drawable.placeholder_image_load)
                .error(R.drawable.placeholder_image_error)
                .into(binding.gameImage)
        }
    }

}