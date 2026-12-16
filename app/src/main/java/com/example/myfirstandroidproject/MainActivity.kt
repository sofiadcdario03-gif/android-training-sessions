package com.example.myfirstandroidproject

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.myfirstandroidproject.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity"
    var binding: ActivityMainBinding? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding?.root)
        binding?.txtText?.text = "Hello world"

        binding?.btnClick?.setOnClickListener {
            binding?.txtText?.text = "Clicked"
        }
        main()
    }

    fun main() {
        val name = "Android"  // string
        val surname = "Kotlin"
        var number = 25 // int
        val double = 25.5 // double
        val float = 25.5f // float

        val concate = name + " " + surname
        number = 26

        if (number < 27) {
            println("Hello $name")
            println("Hello $number")
        } else if (number > 27) {
            println("Hello $double")
            println("Hello $float")
        } else if (number == 27) {
            println("Hello $concate")
        }
    }
}