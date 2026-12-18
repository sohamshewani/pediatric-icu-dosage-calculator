import javax.swing.*;
import java.awt.*;

public class GuiMain {
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Pediatric ICU Dose Calculator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);
            frame.setLayout(new BorderLayout());

            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(4, 2));

            JLabel drugLabel = new JLabel("Drug Name:");
            JTextField drugField = new JTextField();

            JLabel weightLabel = new JLabel("Patient Weight (kg):";)
            JTextField weightField = new JTextField();

            JButton calculateButton = new JButton("Calculate Dose");
            calculateButton.addActionListener(e -> {
                String drugName = drugField.getText();
                double weight = Double.parseDouble(weightField.getText());

                DoseCalculator calculator = new DoseCalculator(drugName, weight);
                try {
                    double dose = calculator.calculate();
                    JOptionPane.showMessageDialog(frame, "Calculated Dose: " + dose);
                } catch (InvalidInputException | SafetyViolationException ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            panel.add(drugLabel);
            panel.add(drugField);
            panel.add(weightLabel);
            panel.add(weightField);
            panel.add(calculateButton);

            frame.add(panel, BorderLayout.CENTER);

            frame.setVisible(true);
        });
    }
}