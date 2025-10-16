package com.example.weeklybite

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView
import com.example.weeklybite.databinding.ActivityMealPlanBinding

class MealPlanActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMealPlanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMealPlanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.groceryBtn.setOnClickListener {
            startActivity(Intent(this, GroceryActivity::class.java))
        }

        binding.menuButton.setOnClickListener {
            binding.drawerLayout.open()
        }

        binding.navView.setNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.nav_settings -> startActivity(Intent(this, SettingsActivity::class.java))
                R.id.nav_about -> startActivity(Intent(this, AboutUsActivity::class.java))
            }
            true
        }
    }
}
