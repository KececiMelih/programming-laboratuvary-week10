
package lab_week10;

import javax.swing.*;
import java.awt.*;

public class Lab_week10 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Workshop Registration");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(720, 340);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new GridLayout(1, 2, 15, 15));

            JPanel leftPanel = new JPanel(new GridLayout(0, 1, 5, 5));

            JTextField nameField = new JTextField();

            JComboBox<String> workshopCombo = new JComboBox<>(new String[]{
                    "",
                    "Robotics",
                    "Design",
                    "Coding"
            });

            JRadioButton morningRadio = new JRadioButton("Morning");
            JRadioButton afternoonRadio = new JRadioButton("Afternoon");
            ButtonGroup sessionGroup = new ButtonGroup();
            sessionGroup.add(morningRadio);
            sessionGroup.add(afternoonRadio);

            JPanel sessionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
            sessionPanel.add(new JLabel("Session:"));
            sessionPanel.add(morningRadio);
            sessionPanel.add(afternoonRadio);

            JCheckBox kitCheckBox = new JCheckBox("Materials kit (+30 TL)");
            JLabel totalFeeLabel = new JLabel("Total fee: 0 TL");
            JLabel warningLabel = new JLabel("");
            warningLabel.setForeground(Color.RED);

            JButton confirmButton = new JButton("Confirm");
            JButton clearButton = new JButton("Clear");

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
            buttonPanel.add(confirmButton);
            buttonPanel.add(clearButton);

            JTextArea summaryArea = new JTextArea();
            summaryArea.setEditable(false);

            leftPanel.add(new JLabel("Participant name:"));
            leftPanel.add(nameField);
            leftPanel.add(new JLabel("Workshop:"));
            leftPanel.add(workshopCombo);
            leftPanel.add(sessionPanel);
            leftPanel.add(kitCheckBox);
            leftPanel.add(totalFeeLabel);
            leftPanel.add(buttonPanel);
            leftPanel.add(warningLabel);

            Runnable updateFee = () -> {
                String selected = (String) workshopCombo.getSelectedItem();
                int fee = 0;
                if ("Robotics".equals(selected)) {
                    fee = 150;
                } else if ("Design".equals(selected)) {
                    fee = 100;
                } else if ("Coding".equals(selected)) {
                    fee = 120;
                }

                if (fee > 0 && kitCheckBox.isSelected()) {
                    fee += 30;
                }
                totalFeeLabel.setText("Total fee: " + fee + " TL");
            };

            workshopCombo.addActionListener(e -> updateFee.run());
            kitCheckBox.addActionListener(e -> updateFee.run());

            confirmButton.addActionListener(e -> {
                String name = nameField.getText().trim();
                String workshop = (String) workshopCombo.getSelectedItem();
                String session = null;
                if (morningRadio.isSelected()) {
                    session = "Morning";
                } else if (afternoonRadio.isSelected()) {
                    session = "Afternoon";
                }

                if (name.isEmpty()) {
                    warningLabel.setText("Enter participant name.");
                    return;
                }
                if (workshop == null || workshop.isEmpty()) {
                    warningLabel.setText("Select a workshop.");
                    return;
                }
                if (session == null) {
                    warningLabel.setText("Select a session.");
                    return;
                }

                warningLabel.setText("");
                updateFee.run();

                String kit = kitCheckBox.isSelected() ? "Yes" : "No";
                String feeText = totalFeeLabel.getText().replace("Total fee: ", "");

                summaryArea.setText(
                        "Name: " + name + "\n" +
                        "Workshop: " + workshop + "\n" +
                        "Session: " + session + "\n" +
                        "Materials kit: " + kit + "\n" +
                        "Total fee: " + feeText
                );
            });

            clearButton.addActionListener(e -> {
                nameField.setText("");
                workshopCombo.setSelectedIndex(0);
                sessionGroup.clearSelection();
                kitCheckBox.setSelected(false);
                warningLabel.setText("");
                summaryArea.setText("");
                totalFeeLabel.setText("Total fee: 0 TL");
            });

            JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
            rightPanel.add(new JLabel("Registration summary"), BorderLayout.NORTH);
            rightPanel.add(new JScrollPane(summaryArea), BorderLayout.CENTER);

            frame.add(leftPanel);
            frame.add(rightPanel);
            frame.setVisible(true);
        });
    }
}