package ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.Color;

import logic.SmartBudgetEngine;

public class AddExpenseUI extends JFrame {

    private JTextField amountField;
    private JTextField dateField;
    private JTextField categoryField;
    private int userId;   // ✅ SINGLE SOURCE OF TRUTH

    public AddExpenseUI(int userId) {
        this.userId = userId;

        setTitle("Add Expense");
        setSize(380, 320);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(Theme.BACKGROUND);

        JLabel title = new JLabel("Add Expense");
        title.setBounds(120, 20, 200, 25);
        title.setForeground(Theme.TEXT);
        title.setFont(Theme.TITLE_FONT);
        add(title);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(30, 70, 100, 25);
        styleLabel(amountLabel);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(140, 70, 180, 25);
        styleField(amountField);
        add(amountField);

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setBounds(30, 110, 150, 25);
        styleLabel(dateLabel);
        add(dateLabel);

        dateField = new JTextField();
        dateField.setBounds(140, 110, 180, 25);
        styleField(dateField);
        add(dateField);

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(30, 150, 100, 25);
        styleLabel(categoryLabel);
        add(categoryLabel);

        categoryField = new JTextField();
        categoryField.setBounds(140, 150, 180, 25);
        styleField(categoryField);
        add(categoryField);

        JButton saveBtn = new JButton("Save Expense");
        saveBtn.setBounds(120, 210, 140, 30);
        styleButton(saveBtn);
        add(saveBtn);

        saveBtn.addActionListener(e -> saveExpense());

        setVisible(true);
    }

    // 🔥 FIXED: uses constructor userId (NOT Session.userId)
    private void saveExpense() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String date = dateField.getText();
            String category = categoryField.getText();

            boolean result =
                SmartBudgetEngine.addExpense(userId, amount, date, category);

            if (result) {
                JOptionPane.showMessageDialog(this,
                        "Expense added successfully");
                dispose();   // closes window → dashboard refresh triggers
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to add expense");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid data");
        }
    }

    private void styleLabel(JLabel label) {
        label.setForeground(Theme.TEXT);
        label.setFont(Theme.NORMAL_FONT);
    }

    private void styleField(JTextField field) {
        field.setBackground(Theme.FIELD);
        field.setForeground(Theme.TEXT);
        field.setCaretColor(Color.WHITE);
        field.setBorder(new LineBorder(Theme.BORDER));
    }

    private void styleButton(JButton btn) {
        btn.setBackground(Theme.BUTTON);
        btn.setForeground(Color.WHITE);
        btn.setFont(Theme.NORMAL_FONT);
        btn.setBorder(new LineBorder(Theme.BORDER));
        btn.setFocusPainted(false);
    }
}
