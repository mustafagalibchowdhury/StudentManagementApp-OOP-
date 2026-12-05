
/*NAME:MUSTAFA GALIB CHOWDHURY.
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

