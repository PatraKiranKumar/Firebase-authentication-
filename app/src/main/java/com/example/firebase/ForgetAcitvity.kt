package com.example.firebase

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firebase.databinding.ActivityForgetAcitvityBinding
import com.google.firebase.auth.FirebaseAuth

class ForgetAcitvity : AppCompatActivity() {
    lateinit var forgetBinding : ActivityForgetAcitvityBinding

    val auth : FirebaseAuth = FirebaseAuth.getInstance()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        forgetBinding = ActivityForgetAcitvityBinding.inflate(layoutInflater)
        val view = forgetBinding.root
        setContentView(view)

        forgetBinding.buttonReset.setOnClickListener {

            val email = forgetBinding.editTextReset.text.toString()

            auth.sendPasswordResetEmail(email).addOnCompleteListener { task ->
                if(task.isSuccessful){
                    Toast.makeText(applicationContext,"We sent a password reset mail to your mail address",
                        Toast.LENGTH_SHORT).show()

                    finish()
                }else{
                    val error = task.exception?.message ?: "Unknown error"
                    Toast.makeText(this, "Failed: $error", Toast.LENGTH_LONG).show()
                }
            }
        }

    }
}