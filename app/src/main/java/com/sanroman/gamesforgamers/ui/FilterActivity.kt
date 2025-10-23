package com.sanroman.gamesforgamers.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.sanroman.gamesforgamers.databinding.ActivityFilterBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class FilterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFilterBinding
    private val filters = arrayListOf("platforms","genres", "stores", "developers")


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFilterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = FilterAdapter(this, filters, { filterName, value, order ->
            onClickFilter(filterName, value, order)
        })

        binding.filterList.adapter = adapter

        binding.btnOrderName.setOnClickListener {
            val intent = Intent(this, GamesActivity::class.java)
            intent.putExtra("order", "name")
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }

        binding.btnOrderReleased.setOnClickListener {
            val intent = Intent(this, GamesActivity::class.java)
            intent.putExtra("order", "released")
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }

    }

    private fun onClickFilter(filter : String, value: String, order: String?) {
        val intent = Intent(this, GamesActivity::class.java)
        intent.putExtra("filter", filter)
        intent.putExtra("value", value)
        intent.putExtra("order", order)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
    }
}