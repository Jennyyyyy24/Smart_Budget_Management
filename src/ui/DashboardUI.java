package ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import logic.SmartBudgetEngine;

public class DashboardUI extends JFrame {

    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;

    public DashboardUI(int userId) {

        setTitle("Smart Budget Dashboard");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(Theme.BACKGROUND);

        JLabel title = new JLabel("Dashboard");
        title.setBounds(180, 20, 200, 30);
        title.setForeground(Theme.TEXT);
        title.setFont(Theme.TITLE_FONT);
        add(title);

        incomeLabel = new JLabel();
        incomeLabel.setBounds(40, 90, 400, 25);
        incomeLabel.setForeground(Theme.TEXT);
        incomeLabel.setFont(Theme.NORMAL_FONT);
        add(incomeLabel);

        expenseLabel = new JLabel();
        expenseLabel.setBounds(40, 130, 400, 25);
        expenseLabel.setForeground(Theme.TEXT);
        expenseLabel.setFont(Theme.NORMAL_FONT);
        add(expenseLabel);

        balanceLabel = new JLabel();
        balanceLabel.setBounds(40, 170, 400, 25);
        balanceLabel.setForeground(Theme.TEXT);
        balanceLabel.setFont(Theme.NORMAL_FONT);
        add(balanceLabel);

        JButton addIncomeBtn = new JButton("Add Income");
        addIncomeBtn.setBounds(160, 230, 160, 35);
        styleButton(addIncomeBtn);
        add(addIncomeBtn);

        JButton addExpenseBtn = new JButton("Add Expense");
        addExpenseBtn.setBounds(160, 280, 160, 35);
        styleButton(addExpenseBtn);
        add(addExpenseBtn);

        // ✅ Add Income
        addIncomeBtn.addActionListener(e -> {
            AddIncomeUI incomeUI = new AddIncomeUI(userId);
            incomeUI.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    refreshDashboard(userId);
                }
            });
        });

        // ✅ Add Expense
        addExpenseBtn.addActionListener(e -> {
            AddExpenseUI expenseUI = new AddExpenseUI(userId);
            expenseUI.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    refreshDashboard(userId);
                }

                @Override
                public void windowDeactivated(WindowEvent e) {
                    refreshDashboard(userId);
                }
            });
        });


        refreshDashboard(userId);
        setVisible(true);
    }

    private void refreshDashboard(int userId) {
        incomeLabel.setText(
            "Total Income : ₹ " + SmartBudgetEngine.getTotalIncome(userId)
        );
        expenseLabel.setText(
            "Total Expense : ₹ " + SmartBudgetEngine.getTotalExpenses(userId)
        );
        balanceLabel.setText(
            "Balance : ₹ " + SmartBudgetEngine.getBalance(userId)
        );
    }

    private void styleButton(JButton btn) {
        btn.setBackground(Theme.BUTTON);
        btn.setForeground(Color.WHITE);
        btn.setFont(Theme.NORMAL_FONT);
        btn.setBorder(new LineBorder(Theme.BORDER));
        btn.setFocusPainted(false);
    }
}
