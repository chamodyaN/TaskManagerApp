# Task Manager App

## Description
This is a simple Android application that allows users to create, view, and manage personal tasks.  
It demonstrates:

- UI design with RecyclerView and Material buttons
- Data persistence using SharedPreferences
- State management using ViewModel
- Basic architecture for a mobile app
- Secure coding practices (input validation and safe data handling)

---

## Screenshots

**Main Screen** – View list of tasks and add new ones:  
![Main Screen](screenshots/Main_Screen.jpeg)

**Add Task Screen** – Add a new task:  
![Add Task Screen](screenshots/Add_Task.jpeg)

**Task Completed / Deleted** – Mark as done or delete task:  
![Task Done](screenshots/Task_Done.jpeg)
![Task Deleted](screenshots/Delete_Task.jpeg)


---

## Features

- Add new tasks
- View all saved tasks
- Delete tasks or mark them as completed
- Data persists after app restart
- Simple and clean UI with proper spacing and colors

---

## Design Choices

- **RecyclerView**: For efficient display of task list
- **ViewModel**: Preserves data on screen rotation
- **SharedPreferences**: Lightweight local storage for simple data
- **Material Design colors**: Purple for Add/Save, Green for Done, Red for Delete
- **Secure coding**: Input validation to prevent empty tasks

---

## Technical Info

- Language: Kotlin
- Minimum SDK: 26
- Android Studio project ready to run
