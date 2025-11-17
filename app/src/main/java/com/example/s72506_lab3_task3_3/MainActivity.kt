package com.example.s72506_lab3_task3_3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.SeekBar
import com.example.s72506_lab3_task3_3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Binding object (generated from activity_main.xml)
    private lateinit var binding: ActivityMainBinding

    // State variables
    private var currentName: String = ""
    private var isGreetingEnabled: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate layout using Data Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {

        // 1. Text change listener on EditText
        binding.edtName.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {
                // Not used
            }

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                currentName = s?.toString()?.trim() ?: ""
                updateGreeting()
            }

            override fun afterTextChanged(s: Editable?) {
                // Not used
            }
        })

        // 2. Switch listener
        binding.switchEnable.setOnCheckedChangeListener { _, isChecked ->
            isGreetingEnabled = isChecked
            updateStatusText()
            updateGreeting()
        }
    }

    private fun updateStatusText() {
        if (isGreetingEnabled) {
            binding.txtStatus.text = "Greeting is enabled."
        } else {
            binding.txtStatus.text = "Greeting is disabled."
        }
    }

    private fun updateGreeting() {
        if (isGreetingEnabled && currentName.isNotEmpty()) {
            binding.txtGreeting.text = "Hello, $currentName!"
        } else if (isGreetingEnabled && currentName.isEmpty()) {
            binding.txtGreeting.text = "Please type your name."
        } else {
            binding.txtGreeting.text = ""
        }
    }
}

