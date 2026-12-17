package com.example.myfirstandroidproject.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myfirstandroidproject.databinding.ActivitySignupBinding
import android.content.SharedPreferences

class SignupActivity : AppCompatActivity() {

    val TAG = "SignupActivity"
    var binding: ActivitySignupBinding? = null

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE)

        binding?.btnSignup?.setOnClickListener {

            if (binding!!.etFullName.text!!.isEmpty()) {
                binding?.etFullName!!.error = "Full name is required"
            }
            else if (binding!!.etEmail.text!!.isEmpty()) {
                binding?.etEmail!!.error = "Email is required"
            }
            else if (binding!!.etContact.text!!.isEmpty()) {
                binding?.etContact!!.error = "Contact Number is required"
            }
            else if (binding!!.etPassword.text!!.isEmpty()) {
                binding?.etPassword!!.error = "Password is required"
            }
            else if (binding!!.etConfirmPassword.text!!.isEmpty()) {
                binding?.etConfirmPassword!!.error = "Confirm password is required"
            }
            else if (binding!!.etPassword.text.toString() != binding!!.etConfirmPassword.text.toString()) {
                binding?.etConfirmPassword!!.error = "Passwords do not match"
            }
            else {

                // Save signup details in SharedPreferences
                val editor = sharedPreferences.edit()
                editor.putString("name", binding?.etFullName?.text.toString())
                editor.putString("contact", binding?.etContact?.text.toString())
                editor.putString("email", binding?.etEmail?.text.toString())
                editor.apply()

                val intent = Intent(this, LoginActivity::class.java)

                intent.putExtra("name", binding?.etFullName?.text.toString())
                intent.putExtra("email", binding?.etEmail?.text.toString())
                intent.putExtra("contact", binding?.etContact?.text.toString())
                intent.putExtra("password", binding?.etPassword?.text.toString())
                intent.putExtra("isRegistered", true)

                startActivity(intent)
            }
        }
    }
}