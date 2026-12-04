# Student Management System

A lightweight desktop GUI application built with **Java Swing** and **AWT** featuring a modern dark card interface for adding, viewing, and managing student academic records in real time.

## Features

- **Add Student Records:** Input Student ID, Full Name, Department, and CGPA with empty-field and numeric validation.
- **CGPA Range Validation:** Ensures entered CGPA values are valid numbers between `0.0` and `4.0` using exception handling.
- **Live Display & Summary Panel:**
  - Instantly displays all added student records in a dark-themed read-only panel.
  - Dynamically calculates and updates **Total Students** and **Average CGPA**.
- **Form & List Controls:**
  - **Add Student** — Validates inputs, appends the record, and updates the live summary.
  - **Clear** — Resets all input fields and status messages.
  - **Clear List** — Wipes all stored records and resets student count and average CGPA.
- **Real-Time Status Feedback:** Color-coded status notifications for validation errors, successful additions, and list resets.
- **Dark Card UI:** Styled with custom dark panels (`JPanel`), compound borders, and themed action buttons.

## Tech Stack

- **Language:** Java (JDK 8 or higher)
- **GUI Framework:** Java Swing (`javax.swing.*`) & AWT (`java.awt.*`)
- **Event Handling:** `ActionListener` (Anonymous Inner Classes)

## Project Structure

```text
StudentManagementApp-OOP-/
├── src/
│   └── StudentManagementApp.java   # Main JFrame dark card UI and event logic
└── README.md
