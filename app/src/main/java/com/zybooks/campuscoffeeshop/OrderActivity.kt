package com.zybooks.campuscoffeeshop

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order)

        val txtUserOrder = findViewById<TextView>(R.id.txtUserOrder)
        val txtOrderSize = findViewById<TextView>(R.id.txtOrderSize)
        val txtOrderName = findViewById<TextView>(R.id.txtOrderName)

        // Read extras

        val userOrder = intent.getStringExtra("userOrder")
        val orderSize = intent.getStringExtra("orderSize")
        val orderName = intent.getStringExtra("orderName")



        txtUserOrder.text = "Order: $userOrder"
        txtOrderSize.text = "Order Size: $orderSize"
        txtOrderName.text = "Name On Order: $orderName"
    }
}