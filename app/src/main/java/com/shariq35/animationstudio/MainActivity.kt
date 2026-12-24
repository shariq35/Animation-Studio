package com.shariq35.animationstudio

import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnCreate).setOnClickListener {
            showMessage("One Click Animation जल्द तैयार होगा")
        }

        findViewById<Button>(R.id.btn3D).setOnClickListener {
            showMessage("3D Cartoon Studio जल्द तैयार होगा")
        }

        findViewById<Button>(R.id.btnCloud).setOnClickListener {
            showMessage("Cloud Effects जल्द तैयार होंगे")
        }

        findViewById<Button>(R.id.btnPhoto).setOnClickListener {
            showMessage("Photo Animation जल्द तैयार होगा")
        }

        findViewById<Button>(R.id.btnText).setOnClickListener {
            showMessage("Text Animation जल्द तैयार होगा")
        }

        findViewById<Button>(R.id.btnVideos).setOnClickListener {
            showMessage("आपके वीडियो यहाँ दिखाई देंगे")
        }

        findViewById<TextView>(R.id.txtWebsite).setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://shariq35.github.io")
            )
            startActivity(intent)
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
