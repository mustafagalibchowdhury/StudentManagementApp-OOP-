import java.awt.*;
import javax.swing.*;

public class ListCardPanel extends JPanel {

    public JLabel listTitle, searchLabel;
    public JTextField searchField;
    public JButton searchButton, showAllRecordsButton;
    public JTextArea displayArea;
    public JLabel summaryLabel;

    public ListCardPanel() {
        Color cardDark = new Color(34, 37, 51);
        Color inputDark = new Color(46, 50, 68);
        Color borderColor = new Color(75, 85, 115);
        Color textLight = new Color(240, 242, 248);
        Color textMuted = new Color(180, 186, 205);

        Color addBtnColor = new Color(16, 130, 175);
        Color listBtnColor = new Color(55, 60, 82);

        Font cardTitleFont = new Font("Arial", Font.BOLD, 15);
        Font inputFont = new Font("Arial", Font.PLAIN, 14);

        setLayout(null);
        setBackground(cardDark);
        setBorder(BorderFactory.createLineBorder(borderColor, 1));
        setBounds(375, 65, 355, 415);

        listTitle = new JLabel("Saved Students:");
        listTitle.setFont(cardTitleFont);
        listTitle.setForeground(textLight);
        listTitle.setBounds(16, 12, 200, 25);
        add(listTitle);

        searchLabel = new JLabel("Search ID:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));
        searchLabel.setForeground(textMuted);
        searchLabel.setBounds(16, 44, 72, 28);
        add(searchLabel);

        searchField = new JTextField();
        searchField.setFont(inputFont);
        searchField.setBackground(inputDark);
        searchField.setForeground(textLight);
        searchField.setCaretColor(textLight);
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1),
                BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        searchField.setBounds(90, 44, 100, 28);
        add(searchField);

        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Arial", Font.BOLD, 12));
        searchButton.setBackground(addBtnColor);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setBorder(BorderFactory.createLineBorder(new Color(56, 189, 248), 1));
        searchButton.setBounds(196, 44, 68, 28);
        add(searchButton);

        showAllRecordsButton = new JButton("Show All");
        showAllRecordsButton.setFont(new Font("Arial", Font.BOLD, 12));
        showAllRecordsButton.setBackground(listBtnColor);
        showAllRecordsButton.setForeground(textLight);
        showAllRecordsButton.setFocusPainted(false);
        showAllRecordsButton.setBorder(BorderFactory.createLineBorder(borderColor, 1));
        showAllRecordsButton.setBounds(269, 44, 70, 28);
        add(showAllRecordsButton);

        displayArea = new JTextArea();
        displayArea.setFont(new Font("Arial", Font.PLAIN, 14));
        displayArea.setEditable(false);
        displayArea.setBackground(inputDark);
        displayArea.setForeground(textLight);
        displayArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(90, 175, 225), 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        displayArea.setBounds(16, 80, 323, 285);
        add(displayArea);

        summaryLabel = new JLabel("Total Students: 0 | Average CGPA: 0.00");
        summaryLabel.setFont(new Font("Arial", Font.BOLD, 13));
        summaryLabel.setForeground(textMuted);
        summaryLabel.setBounds(16, 375, 323, 25);
        add(summaryLabel);
    }
}
