package com.example.techconference   // <-- final package

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import com.example.techconferencceapp.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buy: Button = findViewById(R.id.btnBuyTickets)
        val call: Button = findViewById(R.id.btnCalendar)

        buy.setOnClickListener {
            Toast.makeText(this, "Buy Tickets Clicked", Toast.LENGTH_SHORT).show()
        }

        call.setOnClickListener {
            Toast.makeText(this, "Calendar Clicked", Toast.LENGTH_SHORT).show()
        }
    }
}