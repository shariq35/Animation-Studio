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

        val canvas = findViewById<TextView>(
            R.id.txtMotionCanvas
        )

        findViewById<Button>(R.id.btnMoveLeft).setOnClickListener {
            canvas.animate()
                .translationX(100f)
                .setDuration(1200)
                .withEndAction {
                    canvas.animate()
                        .translationX(-100f)
                        .setDuration(1200)
                        .start()
                }
                .start()
        }

        findViewById<Button>(R.id.btnMoveUp).setOnClickListener {
            canvas.animate()
                .translationY(-70f)
                .setDuration(1200)
                .withEndAction {
                    canvas.animate()
                        .translationY(70f)
                        .setDuration(1200)
                        .start()
                }
                .start()
        }

        findViewById<Button>(R.id.btnCameraZoom).setOnClickListener {
            canvas.animate()
                .scaleX(1.5f)
                .scaleY(1.5f)
                .setDuration(1500)
                .withEndAction {
                    canvas.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(1500)
                        .start()
                }
                .start()
        }

        findViewById<Button>(R.id.btnCameraRotate).setOnClickListener {
            canvas.animate()
                .rotation(360f)
                .setDuration(2000)
                .withEndAction {
                    canvas.rotation = 0f
                }
                .start()
        }

        findViewById<Button>(R.id.btnTimeline).setOnClickListener {
            Toast.makeText(
                this,
                "Timeline Editor अगली स्टेज में बनेगा",
                Toast.LENGTH_SHORT
            ).show()
        }

        findViewById<Button>(R.id.btnPreviewMotion).setOnClickListener {
            canvas.animate().cancel()
            canvas.translationX = 0f
            canvas.translationY = 0f
            canvas.scaleX = 1f
            canvas.scaleY = 1f
            canvas.rotation = 0f

            canvas.animate()
                .translationX(70f)
                .scaleX(1.3f)
                .scaleY(1.3f)
                .rotation(10f)
                .setDuration(2500)
                .withEndAction {
                    canvas.animate()
                        .translationX(0f)
                        .scaleX(1f)
                        .scaleY(1f)
                        .rotation(0f)
                        .setDuration(1500)
                        .start()
                }
                .start()
        }

        findViewById<Button>(R.id.btnExportMotion).setOnClickListener {
            Toast.makeText(
                this,
                "MP4 Video Export Engine अभी बनाना बाकी है",
                Toast.LENGTH_LONG
            ).show()
        }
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

        val input = findViewById<android.widget.EditText>(
            R.id.editMotionText
        )

        val preview = findViewById<TextView>(
            R.id.txtMotionPreview
        )

        findViewById<Button>(R.id.btnTextStyle).setOnClickListener {
            val colors = listOf(
                android.graphics.Color.WHITE,
                android.graphics.Color.YELLOW,
                android.graphics.Color.CYAN,
                android.graphics.Color.MAGENTA
            )

            val next = (preview.tag as? Int ?: 0) % colors.size
            preview.setTextColor(colors[next])
            preview.tag = next + 1
        }

        findViewById<Button>(R.id.btnTextMove).setOnClickListener {
            updateText(input, preview)

            preview.animate()
                .translationX(70f)
                .setDuration(1200)
                .withEndAction {
                    preview.animate()
                        .translationX(-70f)
                        .setDuration(1200)
                        .start()
                }
                .start()
        }

        findViewById<Button>(R.id.btnTextZoom).setOnClickListener {
            updateText(input, preview)

            preview.animate()
                .scaleX(1.5f)
                .scaleY(1.5f)
                .setDuration(1000)
                .withEndAction {
                    preview.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(1000)
                        .start()
                }
                .start()
        }

        findViewById<Button>(R.id.btnTextAnimation).setOnClickListener {
            updateText(input, preview)

            preview.alpha = 0f
            preview.rotation = -15f

            preview.animate()
                .alpha(1f)
                .rotation(0f)
                .setDuration(1500)
                .start()
        }

        findViewById<Button>(R.id.btnExportText).setOnClickListener {
            Toast.makeText(
                this,
                "MP4 Export Engine अगली स्टेज में बनेगा",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun updateText(
        input: android.widget.EditText,
        preview: TextView
    ) {
        val message = input.text.toString().trim()

        if (message.isEmpty()) {
            Toast.makeText(
                this,
                "पहले अपना टेक्स्ट लिखें",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        preview.text = message
    }
}

class VideosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_videos)
    }
}
