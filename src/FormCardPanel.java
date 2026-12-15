import java.awt.*;
import javax.swing.*;

public class FormCardPanel extends JPanel {

    public JLabel formCardTitle;
    public JLabel idLabel, nameLabel, deptLabel, cgpaLabel;
    public JTextField idField, nameField, deptField, cgpaField;
    public JButton addButton, clearButton, showAllButton;
    public JLabel statusLabel;

    public FormCardPanel() {
        Color cardDark = new Color(34, 37, 51);
        Color inputDark = new Color(46, 50, 68);
        Color borderColor = new Color(75, 85, 115);
        Color textLight = new Color(240, 242, 248);
        Color textMuted = new Color(180, 186, 205);

        Color addBtnColor = new Color(16, 130, 175);
        Color clearBtnColor = new Color(185, 72, 72);
        Color listBtnColor = new Color(55, 60, 82);

        Font cardTitleFont = new Font("Arial", Font.BOLD, 15);
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font inputFont = new Font("Arial", Font.PLAIN, 14);
        Font buttonFont = new Font("Arial", Font.BOLD, 14);

        setLayout(null);
        setBackground(cardDark);
        setBorder(BorderFactory.createLineBorder(borderColor, 1));
        setBounds(25, 65, 330, 415);

        formCardTitle = new JLabel("Student Details");
        formCardTitle.setFont(cardTitleFont);
        formCardTitle.setForeground(textLight);
        formCardTitle.setBounds(18, 12, 200, 25);
        add(formCardTitle);

        idLabel = new JLabel("Student ID:");
        idLabel.setFont(labelFont);
        idLabel.setForeground(textMuted);
        idLabel.setBounds(18, 52, 105, 30);
        add(idLabel);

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
        add(idField);

        nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(labelFont);
        nameLabel.setForeground(textMuted);
        nameLabel.setBounds(18, 97, 105, 30);
        add(nameLabel);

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
        add(nameField);

        deptLabel = new JLabel("Department:");
        deptLabel.setFont(labelFont);
        deptLabel.setForeground(textMuted);
        deptLabel.setBounds(18, 142, 105, 30);
        add(deptLabel);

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
        add(deptField);

        cgpaLabel = new JLabel("CGPA:");
        cgpaLabel.setFont(labelFont);
        cgpaLabel.setForeground(textMuted);
        cgpaLabel.setBounds(18, 187, 105, 30);
        add(cgpaLabel);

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
        add(cgpaField);

        addButton = new JButton("Add Student");
        addButton.setFont(buttonFont);
        addButton.setBackground(addBtnColor);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createLineBorder(new Color(56, 189, 248), 1));
        addButton.setBounds(18, 242, 140, 38);
        add(addButton);

        clearButton = new JButton("Clear");
        clearButton.setFont(buttonFont);
        clearButton.setBackground(clearBtnColor);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.setBorder(BorderFactory.createLineBorder(new Color(248, 113, 113), 1));
        clearButton.setBounds(168, 242, 140, 38);
        add(clearButton);

        showAllButton = new JButton("Clear List");
        showAllButton.setFont(buttonFont);
        showAllButton.setBackground(listBtnColor);
        showAllButton.setForeground(textLight);
        showAllButton.setFocusPainted(false);
        showAllButton.setBorder(BorderFactory.createLineBorder(borderColor, 1));
        showAllButton.setBounds(18, 295, 290, 36);
        add(showAllButton);

        statusLabel = new JLabel("");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 13));
        statusLabel.setForeground(new Color(74, 222, 128));
        statusLabel.setBounds(18, 355, 295, 35);
        add(statusLabel);
    }

    public void clearInputs() {
        idField.setText("");
        nameField.setText("");
        deptField.setText("");
        cgpaField.setText("");
    }
}
