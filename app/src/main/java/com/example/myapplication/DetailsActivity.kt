package com.example.myapplication

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailsActivity : Activity() {

    var username: String? = null
    var field1: String? = null
    var field2: String? = null
    var field3: String? = null
    var field4: String? = null
    var field5: String? = null

    fun extractExtras(){
        val username = intent.getStringExtra("username")
        this.username = username

        val field1 = intent.getStringExtra("field1")
        this.field1 = field1

        val field2 = intent.getStringExtra("field2")
        this.field2 = field2

        val field3 = intent.getStringExtra("field3")
        this.field3 = field3

        val field4 = intent.getStringExtra("field4")
        this.field4 = field4

        val field5 = intent.getStringExtra("field5")
        this.field5 = field5
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_details)

        extractExtras()
        initDetails()
    }

    fun initDetails(){
        val field1TextView = findViewById<TextView>(R.id.textViewField1)
        val field2TextView = findViewById<TextView>(R.id.textViewField2)
        val field3TextView = findViewById<TextView>(R.id.textViewField3)
        val field4TextView = findViewById<TextView>(R.id.textViewField4)
        val field5TextView = findViewById<TextView>(R.id.textViewField5)

        field1TextView.text = field1
        field2TextView.text = field2
        field3TextView.text = field3
        field4TextView.text = field4
        field5TextView.text = field5
    }
}