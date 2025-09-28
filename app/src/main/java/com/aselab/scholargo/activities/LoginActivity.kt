package com.aselab.scholargo.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import com.aselab.scholargo.R
import com.google.android.material.button.MaterialButton

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val registerText: TextView = findViewById(R.id.registerText)
        val forgotPasswordText: TextView = findViewById(R.id.forgotPasswordText)
        val loginBtn: MaterialButton = findViewById(R.id.loginBtn)

        registerText.setOnClickListener{
            finish()
        }

        forgotPasswordText.setOnClickListener{
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }

        loginBtn.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            setResult(RESULT_OK, Intent())
            finish()
        }
    }
}