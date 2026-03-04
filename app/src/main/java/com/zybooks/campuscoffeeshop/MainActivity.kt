package com.zybooks.campuscoffeeshop

import android.content.ContentValues.TAG
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val userOrder = findViewById<EditText>(R.id.userOrder)

        val btnSend = findViewById<Button>(R.id.btnSend)

        val sizeCheck = findViewById<RadioGroup>(R.id.sizeCheck)

        val nameMessage = findViewById<EditText>(R.id.nameMessage)


        btnSend.setOnClickListener {
                if (sizeCheck.checkedRadioButtonId == -1) {
                    Toast.makeText(this, "Must Enter Size!", Toast.LENGTH_SHORT).show()

                } else if (userOrder.text.toString()==""){
                    Toast.makeText(this, "Must Enter Order!", Toast.LENGTH_SHORT).show()

                } else if (nameMessage.text.toString()==""){
                    Toast.makeText(this, "Must Enter Name!", Toast.LENGTH_SHORT).show()

                } else {
                val userOrder = userOrder.text.toString()

                val checkedId = sizeCheck.checkedRadioButtonId
                val selectedRadioButton: RadioButton = findViewById(checkedId)

                val selectedValue = selectedRadioButton.text.toString()

                val orderName = nameMessage.text.toString()

                Log.d("EXTRAS_SENT", "Order: $userOrder")
                Log.d("EXTRAS_SENT", "Name: $orderName")
                Log.d("EXTRAS_SENT", "Size: $selectedValue")

                val intent = Intent(this@MainActivity, OrderActivity::class.java)
                intent.putExtra("imageResId", R.drawable.coffeeshop)
                intent.putExtra("userOrder", userOrder)
                intent.putExtra("orderName", orderName)
                intent.putExtra("orderSize", selectedValue)

                startActivity(intent)
            }
        }

    }
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }
}