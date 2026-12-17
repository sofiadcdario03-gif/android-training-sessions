package com.example.myfirstandroidproject.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myfirstandroidproject.databinding.ActivityLoginBinding
import android.content.SharedPreferences

class LoginActivity : AppCompatActivity() {

    val TAG = "LoginActivity"
    var binding: ActivityLoginBinding? = null

    var name = ""
    var email = ""
    var contact = ""
    var password = ""
    var isRegistered = false

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding?.root)
        sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE)

        name = intent.getStringExtra("name").toString()
        email = intent.getStringExtra("email").toString()
        contact = intent.getStringExtra("contact").toString()
        password = intent.getStringExtra("password").toString()
        isRegistered = intent.getBooleanExtra("isRegistered", false)

        binding?.btnLogin?.setOnClickListener {
            if(binding!!.etEmail.text!!.isEmpty()){
                binding?.etEmail!!.error = "Email is required"
            }
            else if(binding?.etPassword!!.text!!.isEmpty()){
                binding?.etPassword!!.error = "Password is required"
            }
            else if (binding!!.etEmail.text.toString() != email) {
                binding?.etEmail!!.error = "Incorrect email"
            }
            else if (binding!!.etPassword.text.toString() != password) {
                binding?.etPassword!!.error = "Incorrect password"
            }
            else{
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("name", name)
                intent.putExtra("email", email)
                intent.putExtra("contact", contact)
                intent.putExtra("isLoggedIn", true)

                startActivity(intent)

                val editor = sharedPreferences.edit()
                editor.putString("email", binding?.etEmail!!.text.toString())
                editor.apply()
            }

        }
    }
}