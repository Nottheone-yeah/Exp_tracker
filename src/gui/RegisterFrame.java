package gui;

import dao.UserDAO;
import models.User;
import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    private final JTextField usernameField = new JTextField(15);
    private final JPasswordField passwordField = new JPasswordField(15);
    private final JTextField emailField = new JTextField(15);

    public RegisterFrame() {
        setTitle("Register");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Create Account", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        p.add(title, g);

        g.gridwidth = 1;
        g.gridy = 1; g.gridx = 0; p.add(new JLabel("Username:"), g);
        g.gridx = 1; p.add(usernameField, g);
        g.gridy = 2; g.gridx = 0; p.add(new JLabel("Password:"), g);
        g.gridx = 1; p.add(passwordField, g);
        g.gridy = 3; g.gridx = 0; p.add(new JLabel("Email:"), g);
        g.gridx = 1; p.add(emailField, g);

        JButton submit = new JButton("Register");
        JButton back = new JButton("Back to Login");
        g.gridy = 4; g.gridx = 0; p.add(submit, g);
        g.gridx = 1; p.add(back, g);

        add(p);

        submit.addActionListener(e -> doRegister());
        back.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void doRegister() {
        String u = usernameField.getText().trim();
        String pw = new String(passwordField.getPassword());
        String em = emailField.getText().trim();
        if (u.isEmpty() || pw.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and password are required.");
            return;
        }
        UserDAO dao = new UserDAO();
        if (dao.usernameExists(u)) {
            JOptionPane.showMessageDialog(this, "Username already taken.");
            return;
        }
        User usr = new User();
        usr.setUsername(u);
        usr.setPassword(pw);
        usr.setEmail(em);
        if (dao.register(usr)) {
            JOptionPane.showMessageDialog(this, "Registered! You can log in now.");
            new LoginFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed.");
        }
    }
}