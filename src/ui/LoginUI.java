package ui;
import ui.SignupUI;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;

public class LoginUI extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginUI() {

        setTitle("Smart Budget Login");
        setSize(350, 260);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(Theme.BACKGROUND);

        JLabel title = new JLabel("Login");
        title.setBounds(140, 20, 100, 25);
        title.setForeground(Theme.TEXT);
        title.setFont(Theme.TITLE_FONT);
        add(title);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 70, 80, 25);
        emailLabel.setForeground(Theme.TEXT);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(110, 70, 180, 25);
        styleField(emailField);
        add(emailField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 110, 80, 25);
        passLabel.setForeground(Theme.TEXT);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(110, 110, 180, 25);
        styleField(passwordField);
        add(passwordField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(120, 160, 100, 30);
        styleButton(loginBtn);
        add(loginBtn);

        loginBtn.addActionListener(e -> login());
        
        JButton signupBtn = new JButton("Sign Up");
        signupBtn.setBounds(120, 200, 100, 25);
        styleButton(signupBtn);
        add(signupBtn);

        signupBtn.addActionListener(e -> {
            new SignupUI();
        });


        setVisible(true);
    }

    private void login() {
        try {
            Connection conn = DBConnection.getConnection();
            String sql =
                "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, emailField.getText());
            ps.setString(2,
                new String(passwordField.getPassword()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("id");
                JOptionPane.showMessageDialog(this,
                        "Login successful");
                new DashboardUI(userId);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid credentials");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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
        btn.setBorder(new LineBorder(Theme.BORDER));
        btn.setFocusPainted(false);
    }
}
