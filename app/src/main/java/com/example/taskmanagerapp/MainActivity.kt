package com.example.taskmanagerapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.taskmanagerapp.databinding.ActivityMainBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TaskViewModel by viewModels()
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize adapter
        adapter = TaskAdapter(mutableListOf(),
            onDelete = { task ->
                viewModel.tasks.value?.remove(task)
                adapter.updateTasks(viewModel.tasks.value ?: mutableListOf())
                saveTasks()
            },
            onComplete = { task ->
                task.isCompleted = true
                adapter.updateTasks(viewModel.tasks.value ?: mutableListOf())
                saveTasks()
            })

        binding.rvTasks.layoutManager = LinearLayoutManager(this)
        binding.rvTasks.adapter = adapter

        // Load tasks from SharedPreferences
        viewModel.tasks.value = loadTasks()
        adapter.updateTasks(viewModel.tasks.value ?: mutableListOf())

        // Add Task button
        binding.btnAddTask.setOnClickListener {
            startActivityForResult(Intent(this, AddTaskActivity::class.java), 100)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK) {
            val task = if (android.os.Build.VERSION.SDK_INT >= 33) {
                data?.getSerializableExtra("task", Task::class.java)
            } else {
                @Suppress("DEPRECATION")
                data?.getSerializableExtra("task") as? Task
            }

            task?.let {
                viewModel.tasks.value?.add(it)
                adapter.updateTasks(viewModel.tasks.value ?: mutableListOf())
                saveTasks()
            }
        }
    }

    // Save tasks to SharedPreferences (simple persistence)
    private fun saveTasks() {
        val sharedPref = getSharedPreferences("tasks_pref", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        val json = Gson().toJson(viewModel.tasks.value)
        editor.putString("tasks", json)
        editor.apply()
    }

    // Load tasks from SharedPreferences
    private fun loadTasks(): MutableList<Task> {
        val sharedPref = getSharedPreferences("tasks_pref", Context.MODE_PRIVATE)
        val json = sharedPref.getString("tasks", null)
        return if (json != null) {
            Gson().fromJson(json, object : TypeToken<MutableList<Task>>() {}.type)
        } else {
            mutableListOf()
        }
    }
}
