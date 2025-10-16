package com.example.weeklybite

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.weeklybite.databinding.ActivityGroceryBinding

class GroceryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGroceryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGroceryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.addItemButton.setOnClickListener {
            val item = binding.itemInput.text.toString()
            if (item.isNotEmpty()) {
                binding.groceryList.append("\n• $item")
                binding.itemInput.text.clear()
            }
        }
    }
}
