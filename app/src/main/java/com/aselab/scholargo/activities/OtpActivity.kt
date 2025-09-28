package com.aselab.scholargo.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import com.aselab.scholargo.R
import com.google.android.material.button.MaterialButton

class OtpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otp)

        val otp1: EditText = findViewById(R.id.otp1)
        val otp2: EditText = findViewById(R.id.otp2)
        val otp3: EditText = findViewById(R.id.otp3)
        val otp4: EditText = findViewById(R.id.otp4)
        val otp5: EditText = findViewById(R.id.otp5)

        val verifyBtn: MaterialButton = findViewById(R.id.verifyBtn);

        otp1.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                if (p0 != null && p0.isNotEmpty()) {
                    otp2.requestFocus()
                }
            }

        })
        otp2.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                if (p0 != null && p0.isNotEmpty()) {
                    otp3.requestFocus()
                } else {
                    otp1.requestFocus()
                }
            }

        })
        otp3.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                if (p0 != null && p0.isNotEmpty()) {
                    otp4.requestFocus()
                } else {
                    otp2.requestFocus()
                }
            }

        })
        otp4.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                if (p0 != null && p0.isNotEmpty()) {
                    otp5.requestFocus()
                } else {
                    otp3.requestFocus()
                }
            }

        })
        otp5.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                if (p0 == null || p0.isEmpty()) {
                    otp4.requestFocus()
                }
            }

        })

        verifyBtn.setOnClickListener{
            startActivity(Intent(this, MainActivity::class.java))
            setResult(RESULT_OK, Intent())
            finish()
        }
    }
}