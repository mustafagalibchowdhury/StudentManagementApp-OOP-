import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventHandlers {

    public static void attachAll(FormCardPanel formCard, ListCardPanel listCard, StudentRecordManager manager) {

        // Add Student বাটনের কাজ
        formCard.addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = formCard.idField.getText().trim();
                String name = formCard.nameField.getText().trim();
                String dept = formCard.deptField.getText().trim();
                String cgpaText = formCard.cgpaField.getText().trim();

                if (id.isEmpty() || name.isEmpty() || dept.isEmpty() || cgpaText.isEmpty()) {
                    formCard.statusLabel.setForeground(new Color(248, 113, 113));
                    formCard.statusLabel.setText("Please fill all fields!");
                    return;
                }

                try {
                    double cgpa = Double.parseDouble(cgpaText);
                    if (cgpa < 0.0 || cgpa > 4.0) {
                        formCard.statusLabel.setForeground(new Color(248, 113, 113));
                        formCard.statusLabel.setText("CGPA must be between 0.0 and 4.0!");
                        return;
                    }

                    manager.addStudentRecord(id, name, dept, cgpa);
                    listCard.displayArea.setText(manager.getAllRecords());
                    listCard.summaryLabel.setText(manager.getSummaryText());

                    formCard.statusLabel.setForeground(new Color(74, 222, 128));
                    formCard.statusLabel.setText("Student Added Successfully");

                    formCard.clearInputs();
                } catch (NumberFormatException ex) {
                    formCard.statusLabel.setForeground(new Color(248, 113, 113));
                    formCard.statusLabel.setText("Invalid CGPA! Enter a number.");
                }
            }
        });

        // Search বাটনের কাজ
        listCard.searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String queryId = listCard.searchField.getText().trim();

                if (queryId.isEmpty()) {
                    formCard.statusLabel.setForeground(new Color(248, 113, 113));
                    formCard.statusLabel.setText("Enter a Student ID to search!");
                    return;
                }

                if (!manager.hasRecords()) {
                    formCard.statusLabel.setForeground(new Color(248, 113, 113));
                    formCard.statusLabel.setText("No student records available!");
                    return;
                }

                int matchCount = manager.countMatches(queryId);
                if (matchCount > 0) {
                    listCard.displayArea.setText(manager.searchById(queryId));
                    formCard.statusLabel.setForeground(new Color(74, 222, 128));
                    formCard.statusLabel.setText("Found " + matchCount + " record for ID: " + queryId);
                } else {
                    listCard.displayArea.setText("");
                    formCard.statusLabel.setForeground(new Color(248, 113, 113));
                    formCard.statusLabel.setText("No student found with ID: " + queryId);
                }
            }
        });

        // Show All বাটনের কাজ
        listCard.showAllRecordsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listCard.searchField.setText("");
                listCard.displayArea.setText(manager.getAllRecords());
                formCard.statusLabel.setForeground(new Color(125, 211, 252));
                formCard.statusLabel.setText("Showing all saved records.");
            }
        });

        // Clear বাটনের কাজ
        formCard.clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                formCard.clearInputs();
                formCard.statusLabel.setText("");
            }
        });

        // Clear List বাটনের কাজ
        formCard.showAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                manager.clearAllRecords();
                listCard.searchField.setText("");
                listCard.displayArea.setText("");
                listCard.summaryLabel.setText("Total Students: 0 | Average CGPA: 0.00");
                formCard.statusLabel.setForeground(new Color(125, 211, 252));
                formCard.statusLabel.setText("All records cleared!");
            }
        });
    }
}
