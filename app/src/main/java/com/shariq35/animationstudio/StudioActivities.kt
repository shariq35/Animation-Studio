package com.shariq35.animationstudio

import android.os.Bundle
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class TemplatesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_templates)
    }
}

class ThreeDActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_3d)
    }
}

class MotionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_motion)
    }
}

class PhotoActivity : AppCompatActivity() {

    private lateinit var photoPreview: ImageView
    private lateinit var placeholder: TextView

    private val photoPicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->

            if (uri != null) {
                photoPreview.setImageURI(uri)
                photoPreview.visibility = ImageView.VISIBLE
                placeholder.visibility = TextView.GONE
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photo)

        photoPreview = findViewById(R.id.photoPreview)
        placeholder = findViewById(R.id.txtPhotoPlaceholder)

        photoPreview.visibility = ImageView.GONE

        findViewById<Button>(R.id.btnSelectPhoto).setOnClickListener {
            photoPicker.launch("image/*")
        }

        findViewById<Button>(R.id.btnPhotoMotion).setOnClickListener {
            animatePhoto(
                PropertyValuesHolder.ofFloat("translationX", -35f, 35f, 0f)
            )
        }

        findViewById<Button>(R.id.btnCameraMotion).setOnClickListener {
            animatePhoto(
                PropertyValuesHolder.ofFloat("translationY", 25f, -25f, 0f)
            )
        }

        findViewById<Button>(R.id.btnZoomMotion).setOnClickListener {
            animatePhoto(
                PropertyValuesHolder.ofFloat("scaleX", 1f, 1.35f, 1f),
                PropertyValuesHolder.ofFloat("scaleY", 1f, 1.35f, 1f)
            )
        }

        findViewById<Button>(R.id.btnParallax).setOnClickListener {
            animatePhoto(
                PropertyValuesHolder.ofFloat("translationX", -45f, 45f, -45f),
                PropertyValuesHolder.ofFloat("scaleX", 1f, 1.2f, 1f),
                PropertyValuesHolder.ofFloat("scaleY", 1f, 1.2f, 1f)
            )
        }

        findViewById<Button>(R.id.btnExportPhoto).setOnClickListener {
            Toast.makeText(
                this,
                "MP4 Export Engine अगली स्टेज में बनेगा",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun animatePhoto(vararg properties: PropertyValuesHolder) {

        if (photoPreview.drawable == null) {
            Toast.makeText(
                this,
                "पहले फोटो चुनें",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        photoPreview.animate().cancel()

        ObjectAnimator.ofPropertyValuesHolder(
            photoPreview,
            *properties
        ).apply {
            duration = 3000
            repeatCount = 1
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
    }
}

class TextActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_text)
    }
}

class VideosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_videos)
    }
}
