package com.example.myfirstandroidproject.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myfirstandroidproject.R
import com.example.myfirstandroidproject.models.Contact
import com.example.myfirstandroidproject.activity.ContactDetailsActivity

class ContactAdapter(private val contacts: List<Contact>) :
    RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contact, parent, false)

        return ContactViewHolder(view)
    }

    class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val txtName: TextView = itemView.findViewById(R.id.txtName)

        val txtPosition: TextView = itemView.findViewById(R.id.txtPosition)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {

        val contact = contacts[position]

        holder.txtName.text = contact.name
        holder.txtPosition.text = contact.position

        holder.itemView.setOnClickListener {

            val intent = Intent(holder.itemView.context, ContactDetailsActivity::class.java)

            intent.putExtra("name", contact.name)
            intent.putExtra("position", contact.position)
            intent.putExtra("age", contact.age)
            intent.putExtra("phoneNumber", contact.phoneNumber)
            intent.putExtra("course", contact.course)
            intent.putExtra("school", contact.school)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return contacts.size
    }
}