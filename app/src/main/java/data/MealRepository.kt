package com.example.weeklybite.data

object MealRepository {
    private val meals = mutableListOf(
        Meal("Monday"),
        Meal("Tuesday"),
        Meal("Wednesday"),
        Meal("Thursday"),
        Meal("Friday"),
        Meal("Saturday"),
        Meal("Sunday")
    )

    fun getMeals(): List<Meal> = meals

    fun updateMeal(day: String, breakfast: String, lunch: String, dinner: String) {
        val meal = meals.find { it.day == day }
        meal?.apply {
            this.breakfast = breakfast
            this.lunch = lunch
            this.dinner = dinner
        }
    }
}
