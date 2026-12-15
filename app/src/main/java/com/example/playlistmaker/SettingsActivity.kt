package com.example.playlistmaker

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.net.toUri
import com.google.android.material.button.MaterialButton

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val backButton = findViewById<MaterialButton>(R.id.btnSettingBack)

        backButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        findViewById<TextView>(R.id.textShare).setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, getString(R.string.share_text))
            }
            startActivity(Intent.createChooser(shareIntent, null))
        }

        findViewById<TextView>(R.id.textSupport).setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = "mailto:${getString(R.string.supportAddress)}?subject=${Uri.encode(getString(R.string.mailTopic))}".toUri()
                putExtra(Intent.EXTRA_TEXT, getString(R.string.mailText))
            }
            startActivity(intent)
        }

        findViewById<TextView>(R.id.textUserContract).setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, getString(R.string.linkUserContract).toUri())
            startActivity(intent)
        }

    }
}