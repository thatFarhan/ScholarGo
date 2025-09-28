package com.aselab.scholargo.activities

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import com.aselab.scholargo.R
import com.google.android.material.button.MaterialButton

class RegisterActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register2)

        val backBtn: ImageView = findViewById(R.id.backBtn)
        val registerBtn: MaterialButton = findViewById(R.id.registerBtn)

        backBtn.setOnClickListener{finish()}

        registerBtn.setOnClickListener{
            resultLauncher.launch(Intent(this, OtpActivity::class.java))
        }
    }
    var resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            setResult(RESULT_OK, Intent())
            finish()
        }
    }
}