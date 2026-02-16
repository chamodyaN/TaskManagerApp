package com.example.taskmanagerapp

import java.io.Serializable

// Data class representing a Task
data class Task(
    var title: String,
    var isCompleted: Boolean = false
) : Serializable
