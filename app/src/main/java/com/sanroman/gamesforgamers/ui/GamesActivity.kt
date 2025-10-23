package com.sanroman.gamesforgamers.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Spinner
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import com.sanroman.gamesforgamers.R
import com.sanroman.gamesforgamers.databinding.ActivityMainBinding
import com.sanroman.gamesforgamers.databinding.ApitestBinding
import com.sanroman.gamesforgamers.databinding.HeaderWelcomeBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlin.toString

@AndroidEntryPoint
class GamesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel : GamesViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.getNumberOfGamesAndPages(1, 50)

        viewModel.loading.onEach { loading ->
            if (loading) {
                binding.loaderGames?.visibility = View.VISIBLE
                binding.gameList?.visibility = View.INVISIBLE
            } else {
                binding.loaderGames?.visibility = View.INVISIBLE
                binding.gameList?.visibility = View.VISIBLE
            }
        }.launchIn(lifecycleScope)

        viewModel.games.onEach { games ->
            binding.gameList?.adapter = GamesAdapter(games ?: emptyList(), { filter() })
        }.launchIn(lifecycleScope)

        viewModel.error.onEach { error ->
            if (error) {
                binding.msgError?.visibility = View.VISIBLE
                binding.btnRetry?.visibility = View.VISIBLE
                binding.btnRetry?.setOnClickListener {
                    val order = intent.getStringExtra("order")
                    val filter = intent.getStringExtra("filter")
                    val value = intent.getStringExtra("value")
                    if(!filter.isNullOrEmpty() && !value.isNullOrEmpty()) {
                        when(filter) {
                            "platforms" -> viewModel.getGamesFilterByPlatform(value, order)
                            "genres" -> viewModel.getGamesFilterByGenre(value, order)
                            "stores" -> viewModel.getGamesFilterByStore(value, order)
                            "developers" -> viewModel.getGamesFilterByDeveloper(value, order)
                            else -> viewModel.getNumberOfGamesAndPages(1, 50)
                        }
                    }else if(!order.isNullOrEmpty()) {
                        when(order) {
                            "name" -> viewModel.getGamesOrderByName(order)
                            "released" -> viewModel.getGamesOrderByReleased(order)
                            else -> viewModel.getNumberOfGamesAndPages(1, 50)
                        }
                    }
                }
            } else {
                binding.msgError?.visibility = View.INVISIBLE
                binding.btnRetry?.visibility = View.INVISIBLE
            }
        }.launchIn(lifecycleScope)

    }

    override fun onStart() {
        super.onStart()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)

    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        val filter = intent.getStringExtra("filter")
        val value = intent.getStringExtra("value")
        val order = intent.getStringExtra("order")
        if(!filter.isNullOrEmpty() && !value.isNullOrEmpty()) {
            when(filter) {
                "platforms" -> viewModel.getGamesFilterByPlatform(value, order)
                "genres" -> viewModel.getGamesFilterByGenre(value, order)
                "stores" -> viewModel.getGamesFilterByStore(value, order)
                "developers" -> viewModel.getGamesFilterByDeveloper(value, order)
                else -> viewModel.getNumberOfGamesAndPages(1, 50)
            }
        }else if(!order.isNullOrEmpty()) {
            when(order) {
                "name" -> viewModel.getGamesOrderByName(order)
                "released" -> viewModel.getGamesOrderByReleased(order)
                else -> viewModel.getNumberOfGamesAndPages(1, 50)
            }
        }
    }

    private fun filter() {
        val intent = Intent(this, FilterActivity::class.java)
        startActivity(intent)
    }
}