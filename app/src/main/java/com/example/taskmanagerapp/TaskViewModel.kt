package com.example.taskmanagerapp

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TaskViewModel : ViewModel() {
    val tasks = MutableLiveData<MutableList<Task>>(mutableListOf())
}
