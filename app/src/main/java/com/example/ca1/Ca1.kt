package com.example.ca1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Ca1 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ca1)

        val name = findViewById<EditText>(R.id.text1)
        val regId = findViewById<EditText>(R.id.text2)
        val category = findViewById<EditText>(R.id.text3)
        val image = findViewById<ImageView>(R.id.img1)
        val btn = findViewById<Button>(R.id.btn)


        image.setOnClickListener {
            Toast.makeText(this, "Image Clicked!", Toast.LENGTH_SHORT).show()
        }


        btn.setOnClickListener {

            val userName = name.text.toString()
            val userRegId = regId.text.toString()
            val userCategory = category.text.toString()

            if (userName.isEmpty() || userRegId.isEmpty() || userCategory.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Registered!\nName: $userName\nID: $userRegId\nCategory: $userCategory",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}

