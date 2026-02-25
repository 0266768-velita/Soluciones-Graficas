package com.example.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = FirebaseAuth.getInstance()

        val login = findViewById<Button>(R.id.button)

        login.setOnClickListener {

            auth.signInWithEmailAndPassword(
                "velita15@gmail.com",
                "vely45"
            ).addOnCompleteListener { task ->

                if (task.isSuccessful) {

                    val user = auth.currentUser

                    Toast.makeText(
                        this,
                        "Usuario Autenticado",
                        Toast.LENGTH_LONG
                    ).show()


                    val intent = Intent(this, Home::class.java)
                    intent.putExtra("email", user?.email)


                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

                    startActivity(intent)

                } else {

                    Toast.makeText(
                        this,
                        task.exception?.message ?: "Error desconocido",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}