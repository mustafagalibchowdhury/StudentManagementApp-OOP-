
**# Student Management System — Project Architecture & Workflow

## 1. Overview
A desktop GUI application built using **Java Swing** and **AWT** following Object-Oriented Programming (OOP) principles to manage student academic records efficiently.

## 2. Project Structure (`src/`)
- **`Main.java`**: Application entry point that initializes and launches the main GUI window.
- **`StudentManagementApp.java`**: Core application class containing the dark-themed `JFrame` UI, event listeners, input validation logic, and record management operations.

## 3. UI & Component Architecture
- **Layout & Theme**: Custom dark-themed interface built on `JFrame` using `setLayout(null)` for precise component positioning.
- **Input Section**: `JTextField` components for capturing **Student ID**, **Name**, **Department**, and **CGPA**.
- **Action Controls**: Interactive `JButton` controls for **Add Student**, **Search by ID**, **Show All**, and **Clear**.
- **Data Display**: Formatted display area (`JTextArea` inside `JScrollPane`) to view individual search results or the complete student list along with summary statistics.

## 4. Step-by-Step Implemented Features
1. **Add Student Record**: Captures student details, prevents empty fields, and appends valid records to the in-memory list.
2. **CGPA Validation**: Ensures entered CGPA values stay within the valid `0.00 – 4.00` range and handles non-numeric input gracefully.
3. **Search by Student ID**: Filters stored records by matching the entered Student ID and displays the result immediately.
4. **Show All & Summary**: Restores the full student list view after a search and updates total record counts.
5. **Clear Form**: Resets all input fields for quick consecutive data entry.**














_____------------____________----------------------------------------------------------------
_______________________________--------------------------------------------------------------------------------







_______________________________________________________________________________________________________________________________________________
/*/*NAME:MUSTAFA GALIB CHOWDHURY.
 ID:251-115-118 */

import javax.swing.*;
import java.awt.event.*;

public class BMICalculator {
    public static void main(String[] args) {

        JFrame frame = new JFrame("BMI Calculator");

        JLabel heightLabel = new JLabel("Height (meter):");
        heightLabel.setBounds(30, 30, 120, 30);

        JTextField heightField = new JTextField();
        heightField.setBounds(160, 30, 120, 30);

        JLabel weightLabel = new JLabel("Weight (kg):");
        weightLabel.setBounds(30, 80, 120, 30);

        JTextField weightField = new JTextField();
        weightField.setBounds(160, 80, 120, 30);

        JButton calculateButton = new JButton("Calculate BMI");
        calculateButton.setBounds(80, 130, 150, 30);

        JLabel resultLabel = new JLabel("Your BMI: ");
        resultLabel.setBounds(80, 180, 250, 30);

        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                double height = Double.parseDouble(
                        heightField.getText());

                double weight = Double.parseDouble(
                        weightField.getText());

                double bmi = weight / (height * height);

                resultLabel.setText(
                        "Your BMI: " + String.format("%.2f", bmi));
            }
        });





        frame.add(heightLabel);
        frame.add(heightField);
        frame.add(weightLabel);
        frame.add(weightField);
        frame.add(calculateButton);
        frame.add(resultLabel);

        frame.setSize(350, 280);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

*\