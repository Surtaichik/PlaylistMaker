package com.example.playlistmaker

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import android.widget.EditText
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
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
            finish()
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


        val recyclerView = findViewById<RecyclerView>(R.id.tracks_recycler)
        recyclerView.layoutManager = LinearLayoutManager(this,  LinearLayoutManager.VERTICAL, false)

        val trackAdapter = TrackAdapter(mockTracks)
        recyclerView.adapter = trackAdapter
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