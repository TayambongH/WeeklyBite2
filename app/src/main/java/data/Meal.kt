package com.example.weeklybite.data

data class Meal(
    val day: String,
    var breakfast: String = "",
    var lunch: String = "",
    var dinner: String = ""
)
