package com.aselab.scholargo.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.aselab.scholargo.R
import com.google.android.material.button.MaterialButton

class ViewScholarshipDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_scholarship_detail)

        val scholarshipText: TextView = findViewById(R.id.scholarshipText)
        val backBtn: ImageView = findViewById(R.id.backBtn)
        val btnBookmark: MaterialButton = findViewById(R.id.btnBookmark)

        scholarshipText.text = intent.getStringExtra("NAME")
        backBtn.setOnClickListener{ finish() }
        btnBookmark.setOnClickListener { Toast.makeText(this, "Beasiswa berhasil disimpan", Toast.LENGTH_LONG).show() }
    }
}