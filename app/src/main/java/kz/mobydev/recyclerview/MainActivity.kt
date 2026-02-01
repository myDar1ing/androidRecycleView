package kz.mobydev.recyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kz.mobydev.recyclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val listOfProducts = listOf<Products>(
            Products("Iphone 16 Pro Max", 1200),
            Products("Samsung Galaxy S24", 800),
            Products("Xiaomi Redmi Note 12 Pro", 500),
            Products("Oppo", 500),
            Products("Honor 20 Lite", 400),
            Products("LG ", 400),
            Products("Lenovo ", 800),
            Products("Realme C3", 300),
            Products("Nokia", 100)
            )

        val adapter = RecycleAdapter()
        binding.recycleView.adapter = adapter
        adapter.submit(listOfProducts)
    }
}