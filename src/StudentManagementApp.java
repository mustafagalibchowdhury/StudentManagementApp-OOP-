import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class StudentManagementApp extends JFrame {

    JLabel titleLabel;
    JLabel formCardTitle, listTitle;
    JLabel idLabel, nameLabel, deptLabel, cgpaLabel;
    JTextField idField, nameField, deptField, cgpaField;
    JButton addButton, clearButton, showAllButton;
    JLabel statusLabel, summaryLabel;
    JTextArea displayArea;
    JPanel formCard, listCard;

    String studentRecords = "";
    int studentCount = 0;
    double totalCgpa = 0.0;

    StudentManagementApp() {
        // Dark Theme Colors
        Color bgDark = new Color(24, 26, 36);
        Color cardDark = new Color(34, 37, 51);
        Color inputDark = new Color(46, 50, 68);
        Color borderColor = new Color(75, 85, 115);
        Color textLight = new Color(240, 242, 248);
        Color textMuted = new Color(180, 186, 205);

        Color addBtnColor = new Color(16, 130, 175);
        Color clearBtnColor = new Color(185, 72, 72);
        Color listBtnColor = new Color(55, 60, 82);

        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(bgDark);
        setSize(740, 560);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        Font titleFont = new Font("Arial", Font.BOLD, 24);
        Font cardTitleFont = new Font("Arial", Font.BOLD, 15);
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font inputFont = new Font("Arial", Font.PLAIN, 14);
        Font buttonFont = new Font("Arial", Font.BOLD, 14);

        // Main Title
        titleLabel = new JLabel("Student Management System", SwingConstants.CENTER);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(textLight);
        titleLabel.setBounds(120, 15, 500, 35);
        add(titleLabel);

        // Left Card Panel (Form + Buttons)
        formCard = new JPanel();
        formCard.setLayout(null);
        formCard.setBackground(cardDark);
        formCard.setBorder(BorderFactory.createLineBorder(borderColor, 1));
        formCard.setBounds(30, 65, 330, 390);
        add(formCard);

        formCardTitle = new JLabel("Student Details");
        formCardTitle.setFont(cardTitleFont);
        formCardTitle.setForeground(textLight);
        formCardTitle.setBounds(18, 12, 200, 25);
        formCard.add(formCardTitle);

        // 1. Student ID
        idLabel = new JLabel("Student ID:");
        idLabel.setFont(labelFont);
        idLabel.setForeground(textMuted);
        idLabel.setBounds(18, 52, 105, 30);
        formCard.add(idLabel);

        idField = new JTextField();
        idField.setFont(inputFont);
        idField.setBackground(inputDark);
        idField.setForeground(textLight);
        idField.setCaretColor(textLight);
        idField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        idField.setBounds(128, 52, 180, 30);
        formCard.add(idField);

        // 2. Full Name
        nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(labelFont);
        nameLabel.setForeground(textMuted);
        nameLabel.setBounds(18, 97, 105, 30);
        formCard.add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(inputFont);
        nameField.setBackground(inputDark);
        nameField.setForeground(textLight);
        nameField.setCaretColor(textLight);
        nameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        nameField.setBounds(128, 97, 180, 30);
        formCard.add(nameField);

        // 3. Department
        deptLabel = new JLabel("Department:");
        deptLabel.setFont(labelFont);
        deptLabel.setForeground(textMuted);
        deptLabel.setBounds(18, 142, 105, 30);
        formCard.add(deptLabel);

        deptField = new JTextField();
        deptField.setFont(inputFont);
        deptField.setBackground(inputDark);
        deptField.setForeground(textLight);
        deptField.setCaretColor(textLight);
        deptField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        deptField.setBounds(128, 142, 180, 30);
        formCard.add(deptField);

        // 4. CGPA
        cgpaLabel = new JLabel("CGPA:");
        cgpaLabel.setFont(labelFont);
        cgpaLabel.setForeground(textMuted);
        cgpaLabel.setBounds(18, 187, 105, 30);
        formCard.add(cgpaLabel);

        cgpaField = new JTextField();
        cgpaField.setFont(inputFont);
        cgpaField.setBackground(inputDark);
        cgpaField.setForeground(textLight);
        cgpaField.setCaretColor(textLight);
        cgpaField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        cgpaField.setBounds(128, 187, 180, 30);
        formCard.add(cgpaField);

        // Buttons inside Form Card
        addButton = new JButton("Add Student");
        addButton.setFont(buttonFont);
        addButton.setBackground(addBtnColor);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createLineBorder(new Color(56, 189, 248), 1));
        addButton.setBounds(18, 240, 140, 38);
        formCard.add(addButton);

        clearButton = new JButton("Clear");
        clearButton.setFont(buttonFont);
        clearButton.setBackground(clearBtnColor);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.setBorder(BorderFactory.createLineBorder(new Color(248, 113, 113), 1));
        clearButton.setBounds(168, 240, 140, 38);
        formCard.add(clearButton);

        showAllButton = new JButton("Clear List");
        showAllButton.setFont(buttonFont);
        showAllButton.setBackground(listBtnColor);
        showAllButton.setForeground(textLight);
        showAllButton.setFocusPainted(false);
        showAllButton.setBorder(BorderFactory.createLineBorder(borderColor, 1));
        showAllButton.setBounds(18, 292, 290, 36);
        formCard.add(showAllButton);

        // Status Label inside Form Card
        statusLabel = new JLabel("");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 13));
        statusLabel.setForeground(new Color(74, 222, 128));
        statusLabel.setBounds(18, 342, 295, 30);
        formCard.add(statusLabel);

        // Right Card Panel (Saved Students + Summary)
        listCard = new JPanel();
        listCard.setLayout(null);
        listCard.setBackground(cardDark);
        listCard.setBorder(BorderFactory.createLineBorder(borderColor, 1));
        listCard.setBounds(380, 65, 325, 390);
        add(listCard);

        listTitle = new JLabel("Saved Students:");
        listTitle.setFont(cardTitleFont);
        listTitle.setForeground(textLight);
        listTitle.setBounds(16, 12, 200, 25);
        listCard.add(listTitle);

        displayArea = new JTextArea();
        displayArea.setFont(new Font("Arial", Font.PLAIN, 14));
        displayArea.setEditable(false);
        displayArea.setBackground(inputDark);
        displayArea.setForeground(textLight);
        displayArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(90, 175, 225), 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        displayArea.setBounds(16, 44, 293, 295);
        listCard.add(displayArea);

        summaryLabel = new JLabel("Total Students: 0 | Average CGPA: 0.00");
        summaryLabel.setFont(new Font("Arial", Font.BOLD, 13));
        summaryLabel.setForeground(textMuted);
        summaryLabel.setBounds(16, 350, 295, 25);
        listCard.add(summaryLabel);

        // Add Button ActionListener
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                String dept = deptField.getText().trim();
                String cgpaText = cgpaField.getText().trim();

                if (id.isEmpty() || name.isEmpty() || dept.isEmpty() || cgpaText.isEmpty()) {
                    statusLabel.setForeground(new Color(248, 113, 113));
                    statusLabel.setText("Please fill all fields!");
                    return;
                }

                try {
                    double cgpa = Double.parseDouble(cgpaText);
                    if (cgpa < 0.0 || cgpa > 4.0) {
                        statusLabel.setForeground(new Color(248, 113, 113));
                        statusLabel.setText("CGPA must be between 0.0 and 4.0!");
                        return;
                    }

                    studentCount++;
                    totalCgpa += cgpa;
                    double avgCgpa = totalCgpa / studentCount;

                    studentRecords += "ID: " + id + " | " + name + " (" + dept + ") - CGPA: " + cgpa + "\n";
                    displayArea.setText(studentRecords);
                    summaryLabel.setText(String.format("Total Students: %d | Average CGPA: %.2f", studentCount, avgCgpa));

                    statusLabel.setForeground(new Color(74, 222, 128));
                    statusLabel.setText("Student Added Successfully!");

                    idField.setText("");
                    nameField.setText("");
                    deptField.setText("");
                    cgpaField.setText("");
                } catch (NumberFormatException ex) {
                    statusLabel.setForeground(new Color(248, 113, 113));
                    statusLabel.setText("Invalid CGPA! Enter a number.");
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
                studentCount = 0;
                totalCgpa = 0.0;
                displayArea.setText("");
                summaryLabel.setText("Total Students: 0 | Average CGPA: 0.00");
                statusLabel.setForeground(new Color(125, 211, 252));
                statusLabel.setText("All records cleared!");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new StudentManagementApp();
    }
}