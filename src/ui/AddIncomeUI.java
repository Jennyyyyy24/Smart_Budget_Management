package ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.Color;
import logic.SmartBudgetEngine;
import ui.Theme;


public class AddIncomeUI extends JFrame {

    private JTextField amountField;
    private JTextField dateField;

    public AddIncomeUI(int userId) {

        setTitle("Add Income");
        setSize(350, 260);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(Theme.BACKGROUND);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(30, 40, 100, 25);
        amountLabel.setForeground(Theme.TEXT);
        amountLabel.setFont(Theme.NORMAL_FONT);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(130, 40, 150, 25);
        amountField.setBackground(Theme.FIELD);
        amountField.setForeground(Theme.TEXT);
        amountField.setCaretColor(Color.WHITE);
        amountField.setBorder(new LineBorder(Theme.BORDER));
        add(amountField);

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setBounds(30, 80, 180, 25);
        dateLabel.setForeground(Theme.TEXT);
        dateLabel.setFont(Theme.NORMAL_FONT);
        add(dateLabel);

        dateField = new JTextField();
        dateField.setBounds(130, 110, 150, 25);
        dateField.setBackground(Theme.FIELD);
        dateField.setForeground(Theme.TEXT);
        dateField.setCaretColor(Color.WHITE);
        dateField.setBorder(new LineBorder(Theme.BORDER));
        add(dateField);

        JButton saveBtn = new JButton("Save");
        saveBtn.setBounds(110, 170, 100, 30);
        saveBtn.setBackground(Theme.BUTTON);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setBorder(new LineBorder(Theme.BORDER));
        saveBtn.setFocusPainted(false);
        saveBtn.setFont(Theme.NORMAL_FONT);
        add(saveBtn);

        saveBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                String date = dateField.getText();

                boolean result = SmartBudgetEngine.addIncome(userId, amount, date);

                if (result) {
                    JOptionPane.showMessageDialog(this, "Income added successfully");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add income");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid data");
            }
        });

        setVisible(true);
    }

}

