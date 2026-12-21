package com.example.myfirstandroidproject.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myfirstandroidproject.databinding.ActivityContactBinding
import com.example.myfirstandroidproject.adapter.ContactAdapter
import com.example.myfirstandroidproject.models.Contact

class ContactActivity : AppCompatActivity() {

    val TAG = "ContactActivity"
    private lateinit var binding: ActivityContactBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityContactBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val contacts = listOf(
            Contact("Lenra Sofia Dario", "Full Stack Developer", 21, "09283372728", "BS Information Technology", "University of Manila"),
            Contact("Emmanuel Agazon", "Mobile Developer", 22, "09123456780", "BS Information Technology", "Adamson University"),
            Contact("Jamie Anne Brizal", "Front End Developer", 22, "09123456781", "BS Information Technology", "FEU Institute of Technology"),
            Contact("Joeverhn Dual", "Quality Assurance", 22, "09123456782", "BS Information Technology", "University of the East"),
            Contact("Khristiane Alistair Dumpit", "Front End Developer", 22, "09123456783", "BS Information Technology", "Mapua University"),
            Contact("John Emmanuel Denum", "Front End Developer", 22, "09123456784", "BS Information Technology", "De La Salle University"),
            Contact("Nicole Jade Macalalad", "Full Stack Developer", 22, "09123456785", "BS Information Technology", "National University"),
            Contact("John Jomer Pragata", "Full Stack Developer", 21, "09123456786", "BS Information Technology", "Ateneo de Manila University"),
            Contact("Chrysdale Soltes", "Project Manager", 22, "09123456787", "BS Information Technology", "Polytechnic University of the Philippines")
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = ContactAdapter(contacts)
    }
}