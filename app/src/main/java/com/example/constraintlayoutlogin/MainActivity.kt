package com.example.constraintlayoutlogin

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {

    //Class variables
    private val dummyEmail = "student@student.wintec.ac.nz"
    private val dummyPassword = "password123"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        // get UI references
        val editEmail = findViewById<EditText>(R.id.editEmail)
        val editPassword = findViewById<EditText>(R.id.editPassword)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)
        val textForgotPassword = findViewById<TextView>(R.id.textForgotPassword)
        val textSignUp = findViewById<TextView>(R.id.textSignUp)

        //Login button click event
        buttonLogin.setOnClickListener{
            val inputEmail = editEmail.text.toString().trim()
            val inputPassword = editPassword.text.toString().trim()

            if (inputEmail == dummyEmail && inputPassword == dummyPassword){
                Toast.makeText(this, "Login Successful", Toast.LENGTH_LONG).show()
            }else{
                Toast.makeText(this, "Invalid Email or Password", Toast.LENGTH_LONG).show()
            }


        }

        //Create a reusable alert function piput alert dialog window
        fun showUnavailableDialog(title: String){
            //Build then construct the dialog
            AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage("This option is unavaliable")
                .setPositiveButton("OK", null)
                .show()
        }

        //Set click listeners
        textForgotPassword.setOnClickListener{
            showUnavailableDialog("Forgot Password")
        }

        textSignUp.setOnClickListener{
            showUnavailableDialog("Sign up")
        }
    }
}