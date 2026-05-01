📋 Task Management System (JavaFX)
👩‍💻 Author

Reem Saeed Alsersawi

Programming 3 Lab – Assignment 2

📌 Overview

The Task Management System is a JavaFX desktop application designed to help users efficiently manage and organize tasks.

The system allows users to:

Add new tasks
View all tasks in a structured interface
Analyze tasks using different filters and statistics
Save and load data using a CSV file

Each task contains:

ID
Title
Status (Open / Closed)
Added By (User name)
Creation Date
🎯 Features
➕ Task Management
Add new tasks through a form
Input validation for all fields
Automatic ID generation
📂 Data Persistence
Load tasks automatically from CSV file on startup
Save tasks after every update
📊 Analysis Features
View tasks by specific user
Display earliest 4 tasks
Find special tasks (start with "a" and 7 letters)
Identify most active user
Count open and closed tasks
Count tasks per user
🎨 User Interface
Modern JavaFX UI
Split-pane layout
Task cards inside ListView
Color-coded status display
Menu bar (File / View / Help)
🏗️ Architecture

The project follows MVC Architecture:

Model: Task.java
View: MainView.fxml
Controller: MainController.java
Utility: FileHandler.java
💾 File Handling
Tasks are stored in a CSV file (tasks.csv)
Data is loaded automatically when the application starts
Updates are saved instantly after changes
🛠️ Technologies Used
Java
JavaFX
FXML
MVC Design Pattern
File Handling (CSV)
Java Streams API
🚀 How to Run
Open the project in NetBeans or IntelliJ
Ensure JavaFX is configured
Run Main.java
The application will load automatically
📷 UI Preview

(Add screenshots here if available)

📌 Notes
Input validation is implemented for all fields
UI updates dynamically after every action
Designed for educational purposes (JavaFX Lab Assignment)
🏆 Project Goal

This project demonstrates:

Object-Oriented Programming (OOP)
MVC architecture design
File handling in Java
JavaFX GUI development
Data analysis using Streams
📧 Contact

For any questions:
Reem Saeed Alsersawi
