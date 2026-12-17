package com.example.myfirstandroidproject.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myfirstandroidproject.databinding.ActivitySignupBinding

class SignupActivity : AppCompatActivity() {

    val TAG = "SignupActivity"
    var binding: ActivitySignupBinding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding?.root)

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
                startActivity(Intent(this, LoginActivity::class.java))
            }

        }
    }
}
