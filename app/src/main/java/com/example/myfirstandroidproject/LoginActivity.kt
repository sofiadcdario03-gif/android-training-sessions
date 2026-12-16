package com.example.myfirstandroidproject

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myfirstandroidproject.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    val TAG = "LoginActivity"
    var binding: ActivityLoginBinding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        binding?.btnLogin?.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}