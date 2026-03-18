package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    val _PASSWORD = "12345"
    val _USERNAME = "JusMe"

    var username: String? = null



    inline fun<reified C> changeSceneTo(){
        val intent = Intent(this, C::class.java)
        intent.putExtra("username", username)

        startActivity(intent)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.layout_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        initButtons()

    }

    fun authenticate(){
        val usernameField = findViewById<EditText>(R.id.editTextUsername)
        val passwordField = findViewById<EditText>(R.id.editTextPassword)

        if(usernameField.text.isNullOrBlank()){
            Toast.makeText(
                this,
                "Username is Empty",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if(passwordField.text.isNullOrBlank()){
            Toast.makeText(
                this,
                "Password is Empty",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if(usernameField.text.toString().trim() != _USERNAME ||
            passwordField.text.toString().trim() != _PASSWORD
            ){
            Toast.makeText(
                this,
                "Invalid Credential",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        username = usernameField.text.toString().trim();


        changeSceneTo<EntryActivity>()
    }

    fun initButtons(){
        val loginButton = findViewById<Button>(R.id.buttonLogin)

        loginButton.setOnClickListener { authenticate() }
    }

}