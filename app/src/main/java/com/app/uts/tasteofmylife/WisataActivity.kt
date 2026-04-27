package com.app.uts.tasteofmylife

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WisataActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wisata)

        val btnBack = findViewById<Button>(R.id.btnKembali)

        btnBack.setOnClickListener {
            finish()
        }
    }
}