package com.sanroman.gamesforgamers.ui

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import com.sanroman.gamesforgamers.R
import com.sanroman.gamesforgamers.databinding.FilterItemBinding

class FilterAdapter(
    private val context: Context,
    private val filters: ArrayList<String>,
    private val onFilterClick: (filterName: String, value: String, radioButtonOrder: String?) -> Unit
) : ArrayAdapter<String>(context, R.layout.filter_item, R.id.title_filter, filters) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val binding: FilterItemBinding
        val view: View

        if (convertView == null) {
            binding = FilterItemBinding.inflate(LayoutInflater.from(context), parent, false)
            view = binding.root
            view.tag = binding
        } else {
            view = convertView
            binding = view.tag as FilterItemBinding
        }

        val filterName = filters[position]
        binding.titleFilter.text = filterName

        // Manejar el click del botón "Filtrar"
        binding.filterButton.setOnClickListener {
            val radioBtnSelected = binding.radioGroupOrder.checkedRadioButtonId
            val radioButton = view.findViewById<RadioButton?>(radioBtnSelected)
            val order = radioButton?.tag?.toString() ?: ""
            val value = binding.inputGameName.text.toString().trim()
            onFilterClick(filterName, value, order)
        }

        return view
    }
}