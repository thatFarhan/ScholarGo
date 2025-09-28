package com.aselab.scholargo.activities

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import com.aselab.scholargo.R
import com.google.android.material.button.MaterialButton

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val loginText: TextView = findViewById(R.id.loginText)
        val registerBtn: MaterialButton = findViewById(R.id.registerBtn)

        loginText.setOnClickListener{
            resultLauncher.launch(Intent(this, LoginActivity::class.java))
        }

        registerBtn.setOnClickListener{
            resultLauncher.launch(Intent(this, RegisterActivity2::class.java))
        }
    }

    var resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            finish()
        }
    }
}