package com.example.weeklybite.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.weeklybite.R
import com.example.weeklybite.data.Meal

class MealAdapter(private val meals: List<Meal>) :
    RecyclerView.Adapter<MealAdapter.MealViewHolder>() {

    inner class MealViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val dayText: TextView = view.findViewById(R.id.dayText)
        val breakfastText: TextView = view.findViewById(R.id.breakfastText)
        val lunchText: TextView = view.findViewById(R.id.lunchText)
        val dinnerText: TextView = view.findViewById(R.id.dinnerText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_meal, parent, false)
        return MealViewHolder(view)
    }

    override fun onBindViewHolder(holder: MealViewHolder, position: Int) {
        val meal = meals[position]
        holder.dayText.text = meal.day
        holder.breakfastText.text = "Breakfast: ${meal.breakfast}"
        holder.lunchText.text = "Lunch: ${meal.lunch}"
        holder.dinnerText.text = "Dinner: ${meal.dinner}"
    }

    override fun getItemCount(): Int = meals.size
}
