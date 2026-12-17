package com.example.myfirstandroidproject.activity

import android.os.Bundle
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

        for (i in 1 .. 10){
            println(TAG+"loop"+i)
        }
        add(2, 3)
        val user = User("John", age= 30)
        println("UserClass:" + user.name)
        println("UserClass:" + user.age)

        val user1 = User1("Lenra", 90, 2023154413)

        if (user1.marks >= 40) {
            println("Student Name: ${user1.name}")
            println("Roll Number: ${user1.rollNumber}")
            println("Marks: ${user1.marks}")
            println("Student-Results: PASS")
        } else {
            println("Student Name: ${user1.name}")
            println("Roll Number: ${user1.rollNumber}")
            println("Marks: ${user1.marks}")
            println("Student-Results: FAIL")
        }
    }

    fun add(a:Int, b:Int){
        println("FunAdd:"+ a+b)
    }

    data class User1(val name: String, val marks: Int, val rollNumber: Int)
    data class User(val name: String, val age: Int)

}