package com.aselab.scholargo.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.aselab.scholargo.R

class WelcomeScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome_screen)

        val text1: TextView = findViewById(R.id.welcomeText1)
        val text2: TextView = findViewById(R.id.welcomeText2)
        val btnNext: Button = findViewById(R.id.btnNext)
        val registerInstitutuon: ImageView = findViewById(R.id.registerInstitution)

        var clickedOnce: Boolean = false;

        btnNext.setOnClickListener{
            if (clickedOnce){
                startActivity(Intent(this, RegisterActivity::class.java))
                finish()
            } else {
                text1.text = "Satu Sentuhan,\nSeribu Kesempatan"
                text2.text = "Semua orang punya mimpi dan setiap\nmimpi butuh kesempatan. Hami hadir\nuntuk mendekatkan kamu pada peluang\nitu"
                clickedOnce = true;
            }
        }

        registerInstitutuon.setOnClickListener{
            startActivity(Intent(this, RegisterInstitutionActivity::class.java))
        }
    }
}