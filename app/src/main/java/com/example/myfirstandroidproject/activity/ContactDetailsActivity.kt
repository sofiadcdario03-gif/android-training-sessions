package com.example.myfirstandroidproject.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myfirstandroidproject.databinding.ActivityContactDetailsBinding

class ContactDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityContactDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityContactDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // get contact details from Intent
        val name = intent.getStringExtra("name")
        val position = intent.getStringExtra("position")
        val age = intent.getIntExtra("age", 0)
        val phoneNumber = intent.getStringExtra("phoneNumber")
        val course = intent.getStringExtra("course")
        val school = intent.getStringExtra("school")

        // display contact details
        binding.txtName.text = name
        binding.txtPosition.text = position
        binding.txtAge.text = "Age: $age"
        binding.txtPhoneNumber.text = "Contact Number: $phoneNumber"
        binding.txtCourse.text = "Course: $course"
        binding.txtSchool.text = "School: $school"

        // back
        binding.btnBack.setOnClickListener {
            finish()
        }


    }
}