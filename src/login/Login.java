package login;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Login extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public Login() {
        setTitle("Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 🔷 MAIN PANEL (like EntryGate style)
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        add(mainPanel);

        // 🔷 TITLE
        JLabel title = new JLabel("LOGIN", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(140, 10, 120, 30);
        mainPanel.add(title);

        // 🔷 USERNAME
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 60, 100, 30);
        mainPanel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 60, 150, 30);
        mainPanel.add(usernameField);

        // 🔷 PASSWORD
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 110, 100, 30);
        mainPanel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 110, 150, 30);
        mainPanel.add(passwordField);

        // 🔷 BUTTONS
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(80, 170, 100, 30);
        loginBtn.setBackground(new Color(0, 102, 204));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        mainPanel.add(loginBtn);

        JButton registerBtn = new JButton("Create Account");
        registerBtn.setBounds(200, 170, 150, 30);
        registerBtn.setBackground(new Color(0, 153, 76));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFocusPainted(false);
        mainPanel.add(registerBtn);

        // 🔐 LOGIN ACTION (UNCHANGED)
        loginBtn.addActionListener(e -> loginUser());

        // 🆕 REGISTER ACTION (UNCHANGED)
        registerBtn.addActionListener(e -> {
            dispose();
            new Register();
        });

        setVisible(true);
    }

    private void loginUser() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/parking_db", "root", "coco9897");

            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose();
                new admin.Dashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}