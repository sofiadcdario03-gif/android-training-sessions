package com.example.myfirstandroidproject.activity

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
            if(binding!!.etEmail.text!!.isEmpty()){
                binding?.etEmail!!.error = "Email is required"
            }
            else if(binding?.etPassword!!.text!!.isEmpty()){
                binding?.etPassword!!.error = "Password is required"
            }
            else{
                startActivity(Intent(this, MainActivity::class.java))
            }

        }
    }
}