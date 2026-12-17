package com.example.myfirstandroidproject.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myfirstandroidproject.databinding.ActivityCounterBinding

class CounterActivity : AppCompatActivity() {

    val TAG = "CounterActivity"

    var binding: ActivityCounterBinding? = null

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCounterBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        binding?.btnCountIncrease?.setOnClickListener {
            count++
            updateCount()
        }

        binding?.btnCountDecrease?.setOnClickListener {
            count--
            updateCount()
        }

        binding?.btnReset?.setOnClickListener {
            count = 0
            updateCount()
        }
    }

    private fun updateCount() {
        binding?.tvCount?.text = count.toString()
    }

}