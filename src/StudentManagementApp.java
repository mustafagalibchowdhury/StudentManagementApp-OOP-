
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementApp extends JFrame {

    JLabel titleLabel;
    JLabel idLabel, nameLabel, deptLabel, cgpaLabel;
    JTextField idField, nameField, deptField, cgpaField;
    JButton addButton, clearButton, showAllButton;
    JLabel statusLabel;
    JTextArea displayArea;

    String studentRecords = "";

    StudentManagementApp() {
        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setSize(700, 520);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        Font titleFont = new Font("Arial", Font.BOLD, 22);
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font buttonFont = new Font("Arial", Font.BOLD, 14);

        titleLabel = new JLabel("Student Management System");
        titleLabel.setFont(titleFont);
        titleLabel.setBounds(190, 15, 350, 35);
        add(titleLabel);

        idLabel = new JLabel("Student ID:");
        idLabel.setFont(labelFont);
        idLabel.setBounds(40, 75, 110, 30);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(150, 75, 180, 30);
        add(idField);

        nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(labelFont);
        nameLabel.setBounds(40, 120, 110, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 120, 180, 30);
        add(nameField);

        deptLabel = new JLabel("Department:");
        deptLabel.setFont(labelFont);
        deptLabel.setBounds(40, 165, 110, 30);
        add(deptLabel);

        deptField = new JTextField();
        deptField.setBounds(150, 165, 180, 30);
        add(deptField);

        cgpaLabel = new JLabel("CGPA:");
        cgpaLabel.setFont(labelFont);
        cgpaLabel.setBounds(40, 210, 110, 30);
        add(cgpaLabel);

        cgpaField = new JTextField();
        cgpaField.setBounds(150, 210, 180, 30);
        add(cgpaField);

        // Buttons
        addButton = new JButton("Add Student");
        addButton.setFont(buttonFont);
        addButton.setBackground(Color.GRAY);
        addButton.setForeground(Color.WHITE);
        addButton.setBounds(40, 265, 135, 40);
        add(addButton);

        clearButton = new JButton("Clear");
        clearButton.setFont(buttonFont);
        clearButton.setBounds(195, 265, 135, 40);
        add(clearButton);

        showAllButton = new JButton("Clear List");
        showAllButton.setBounds(40, 320, 290, 35);
        add(showAllButton);

        // Status Label
        statusLabel = new JLabel("");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setForeground(Color.BLUE);
        statusLabel.setBounds(40, 370, 300, 30);
        add(statusLabel);

        // Display Area
        JLabel listTitle = new JLabel("Saved Students:");
        listTitle.setFont(labelFont);
        listTitle.setBounds(370, 50, 200, 25);
        add(listTitle);

        displayArea = new JTextArea();
        displayArea.setFont(new Font("Arial", Font.PLAIN, 14));
        displayArea.setEditable(false);
        displayArea.setBackground(new Color(245, 245, 245));
        displayArea.setBounds(370, 75, 280, 350);
        add(displayArea);

        // Add Button ActionListener
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String id = idField.getText();
                String name = nameField.getText();
                String dept = deptField.getText();
                String cgpa = cgpaField.getText();

                if (id.isEmpty() || name.isEmpty() || dept.isEmpty() || cgpa.isEmpty()) {
                    statusLabel.setForeground(Color.RED);
                    statusLabel.setText("Please fill all fields!");
                } else {
                    studentRecords += "ID: " + id + " | " + name + " (" + dept + ") - CGPA: " + cgpa + "\n";
                    displayArea.setText(studentRecords);

                    statusLabel.setForeground(new Color(0, 128, 0));
                    statusLabel.setText("Student Added Successfully!");

                    idField.setText("");
                    nameField.setText("");
                    deptField.setText("");
                    cgpaField.setText("");
                }
            }
        });

        // Clear Fields Button ActionListener
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                idField.setText("");
                nameField.setText("");
                deptField.setText("");
                cgpaField.setText("");
                statusLabel.setText("");
            }
        });

        // Clear All Records Button ActionListener
        showAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                studentRecords = "";
                displayArea.setText("");
                statusLabel.setForeground(Color.BLUE);
                statusLabel.setText("All records cleared!");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new StudentManagementApp();
    }
}
