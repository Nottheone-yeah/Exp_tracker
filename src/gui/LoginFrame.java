package gui;

import dao.UserDAO;
import models.User;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final JTextField usernameField = new JTextField(15);
    private final JPasswordField passwordField = new JPasswordField(15);

    public LoginFrame() {
        setTitle("Expense Tracker - Login");
        setSize(400, 280);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Expense Tracker Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        p.add(title, g);

        g.gridwidth = 1;
        g.gridy = 1; g.gridx = 0; p.add(new JLabel("Username:"), g);
        g.gridx = 1; p.add(usernameField, g);

        g.gridy = 2; g.gridx = 0; p.add(new JLabel("Password:"), g);
        g.gridx = 1; p.add(passwordField, g);

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        g.gridy = 3; g.gridx = 0; p.add(loginBtn, g);
        g.gridx = 1; p.add(registerBtn, g);

        add(p);

        loginBtn.addActionListener(e -> doLogin());
        registerBtn.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
            dispose();
        });
        getRootPane().setDefaultButton(loginBtn);
    }

    private void doLogin() {
        String u = usernameField.getText().trim();
        String pw = new String(passwordField.getPassword());
        if (u.isEmpty() || pw.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }
        User user = new UserDAO().login(u, pw);
        if (user != null) {
            new DashboardFrame(user).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.");
        }
    }
}