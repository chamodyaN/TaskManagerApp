package com.example.taskmanagerapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.taskmanagerapp.databinding.ActivityAddTaskBinding

class AddTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddTaskBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSaveTask.setOnClickListener {
            val title = binding.etTaskTitle.text.toString().trim()

            // Secure coding practice: Input validation
            if (title.isEmpty()) {
                binding.etTaskTitle.error = "Title required"
                return@setOnClickListener
            }

            val task = Task(title)
            val resultIntent = Intent()
            resultIntent.putExtra("task", task)
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}
