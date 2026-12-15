package com.example.playlistmaker

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageView
import androidx.core.widget.addTextChangedListener
import androidx.core.widget.doOnTextChanged
import com.example.playlistmaker.Utils.hideKeyboard
import com.google.android.material.button.MaterialButton

class SerchActivity : AppCompatActivity() {
    private lateinit var searchEditText: EditText
    private var savedText: String = ""

    @SuppressLint("WrongViewCast", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_serch)

        val backButton = findViewById<MaterialButton>(R.id.btnSerchBack)

        backButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        searchEditText = findViewById<EditText>(R.id.searchEditText)
        val clearButton = findViewById<MaterialButton>(R.id.btnClear)


        searchEditText.addTextChangedListener(
            onTextChanged = { text, _, _, _ ->
                clearButton.isVisible = !text.isNullOrBlank()
                savedText = text.toString()
            }
        )

        clearButton.setOnClickListener {
            searchEditText.setText("")
            searchEditText.hideKeyboard()
        }

        if (savedInstanceState != null) {
            savedText = savedInstanceState.getString(SEARCH_TEXT_KEY, "")
            searchEditText.setText(savedText)
        }
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)

        savedText = savedInstanceState.getString(SEARCH_TEXT_KEY, "")
        searchEditText.setText(savedText)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(SEARCH_TEXT_KEY, savedText)
    }

    companion object {
        private const val SEARCH_TEXT_KEY = "SEARCH_TEXT_KEY"
    }
}