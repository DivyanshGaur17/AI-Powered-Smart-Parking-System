package login;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Register extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public Register() {
        setTitle("User Register");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // ✅ important

        // 🔷 MAIN PANEL (UI upgrade)
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        add(mainPanel);

        // 🔷 TITLE
        JLabel title = new JLabel("REGISTER", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(100, 5, 150, 30);
        mainPanel.add(title);

        // 🔷 USERNAME
        JLabel u = new JLabel("Username:");
        u.setBounds(50, 40, 100, 25);
        mainPanel.add(u);

        usernameField = new JTextField();
        usernameField.setBounds(150, 40, 120, 25);
        mainPanel.add(usernameField);

        // 🔷 PASSWORD
        JLabel p = new JLabel("Password:");
        p.setBounds(50, 80, 100, 25);
        mainPanel.add(p);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 80, 120, 25);
        mainPanel.add(passwordField);

        // 🔷 BUTTON
        JButton btn = new JButton("Register");
        btn.setBounds(110, 130, 120, 30);
        btn.setBackground(new Color(0, 153, 76));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        mainPanel.add(btn);

        // 🔐 ACTION (UNCHANGED)
        btn.addActionListener(e -> registerUser());

        // 🔴 HANDLE WINDOW CLOSE (VERY IMPORTANT FIX)
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                dispose();          // close register
                new Login();        // go back to login
            }
        });

        setVisible(true);
    }

    private void registerUser() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields!");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/parking_db", "root", "coco9897"
            );

            String sql = "INSERT INTO users(username,password) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registered Successfully!");
            dispose();
            new Login();

        } catch (SQLIntegrityConstraintViolationException ex) {
            JOptionPane.showMessageDialog(this, "Username already exists!");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}