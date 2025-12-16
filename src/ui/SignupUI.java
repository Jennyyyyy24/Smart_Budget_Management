package ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.Color;

import logic.SmartBudgetEngine;

public class SignupUI extends JFrame {

    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;

    public SignupUI() {

        setTitle("Sign Up");
        setSize(380, 320);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(Theme.BACKGROUND);

        JLabel title = new JLabel("Create Account");
        title.setBounds(110, 20, 200, 30);
        title.setForeground(Theme.TEXT);
        title.setFont(Theme.TITLE_FONT);
        add(title);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(40, 80, 100, 25);
        styleLabel(nameLabel);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(140, 80, 180, 25);
        styleField(nameField);
        add(nameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(40, 120, 100, 25);
        styleLabel(emailLabel);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(140, 120, 180, 25);
        styleField(emailField);
        add(emailField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(40, 160, 100, 25);
        styleLabel(passLabel);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(140, 160, 180, 25);
        styleField(passwordField);
        add(passwordField);

        JButton signupBtn = new JButton("Sign Up");
        signupBtn.setBounds(130, 220, 120, 30);
        styleButton(signupBtn);
        add(signupBtn);

        signupBtn.addActionListener(e -> {

            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            // 🔒 Validation: no empty fields allowed
            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "All fields are mandatory!",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success =
                SmartBudgetEngine.registerUser(name, email, password);

            if (success) {
                JOptionPane.showMessageDialog(this,
                        "Account created successfully!");
                dispose();
                new LoginUI();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Signup failed. Email may already exist.");
            }
        });


        setVisible(true);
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
