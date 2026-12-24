package com.shariq35.animationstudio

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnCreate).setOnClickListener {
            openScreen(TemplatesActivity::class.java)
        }

        findViewById<Button>(R.id.btn3D).setOnClickListener {
            openScreen(ThreeDActivity::class.java)
        }

        findViewById<Button>(R.id.btnCloud).setOnClickListener {
            openScreen(MotionActivity::class.java)
        }

        findViewById<Button>(R.id.btnPhoto).setOnClickListener {
            openScreen(PhotoActivity::class.java)
        }

        findViewById<Button>(R.id.btnText).setOnClickListener {
            openScreen(TextActivity::class.java)
        }

        findViewById<Button>(R.id.btnVideos).setOnClickListener {
            openScreen(VideosActivity::class.java)
        }

        findViewById<TextView>(R.id.txtWebsite).setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://shariq35.github.io")
            )
            startActivity(intent)
        }
    }

    private fun openScreen(screen: Class<*>) {
        startActivity(Intent(this, screen))
    }
}
