package com.example.myapplication

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EntryActivity : Activity() {

    var username: String? = null
    var field1: String? = null
    var field2: String? = null
    var field3: String? = null
    var field4: String? = null
    var field5: String? = null

    inline fun<reified C> changeSceneTo(){
        val intent = Intent(this, C::class.java)
        intent.putExtra("username", username)

        intent.putExtra("field1", field1)
        intent.putExtra("field2", field2)
        intent.putExtra("field3", field3)
        intent.putExtra("field4", field4)
        intent.putExtra("field5", field5)

        startActivity(intent)
    }

    fun extractExtras(){
        val username = intent.getStringExtra("username")
        assert(username != null)

        this.username = username
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_entry)

        extractExtras()
        initButton()
    }

    fun isInputEmpty(editText: EditText, err_msg: String): Boolean{

        if(editText.text.isNullOrEmpty()){
            Toast.makeText(
                this,
                err_msg,
                Toast.LENGTH_SHORT
            ).show()
            return true
        }

        return false
    }

    fun validateInputs(){
        val fieldInput1 = findViewById<EditText>(R.id.editTextField1)
        val fieldInput2 = findViewById<EditText>(R.id.editTextField2)
        val fieldInput3 = findViewById<EditText>(R.id.editTextField3)
        val fieldInput4 = findViewById<EditText>(R.id.editTextField4)
        val fieldInput5 = findViewById<EditText>(R.id.editTextField5)

        if(isInputEmpty(fieldInput1, "Field1 is Empty")) return
        this.field1 = fieldInput1.text.toString()

        if(isInputEmpty(fieldInput2, "Field2 is Empty")) return
        this.field2 = fieldInput2.text.toString()

        if(isInputEmpty(fieldInput3, "Field3 is Empty")) return
        this.field3 = fieldInput3.text.toString()

        if(isInputEmpty(fieldInput4, "Field4 is Empty")) return
        this.field4 = fieldInput4.text.toString()

        if(isInputEmpty(fieldInput5, "Field5 is Empty")) return
        this.field5 = fieldInput5.text.toString()

        Toast.makeText(
            this,
            "Entry is Saved!",
            Toast.LENGTH_SHORT
        ).show()

        changeSceneTo<DetailsActivity>()

    }

    fun initButton(){
        val saveButton = findViewById<Button>(R.id.buttonSave)
        saveButton.setOnClickListener { validateInputs() }
    }
}