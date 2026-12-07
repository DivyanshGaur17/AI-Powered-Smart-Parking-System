package parking;

import util.EmailSender;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;

public class EntryGate extends JFrame {

    JTextField txtVehicle, txtOwner, txtMobile, txtType, txtPin, txtEmail;
    JButton btnSave;

    public EntryGate() {

        setTitle("Entry Gate");
        setSize(600, 500);
        setLocationRelativeTo(null); // center
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 🌈 BACKGROUND PANEL
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 240, 240));

        // 📦 CARD PANEL
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 🔥 TITLE
        JLabel title = new JLabel("ENTRY GATE", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.DARK_GRAY);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        // 🚗 VEHICLE
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Vehicle No:"), gbc);

        gbc.gridx = 1;
        txtVehicle = new JTextField(15);
        card.add(txtVehicle, gbc);

        // 👤 OWNER
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Owner:"), gbc);

        gbc.gridx = 1;
        txtOwner = new JTextField(15);
        card.add(txtOwner, gbc);

        // 📱 MOBILE
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Mobile:"), gbc);

        gbc.gridx = 1;
        txtMobile = new JTextField(15);
        card.add(txtMobile, gbc);

        // 🚙 TYPE
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Type:"), gbc);

        gbc.gridx = 1;
        txtType = new JTextField(15);
        card.add(txtType, gbc);

        // 🔐 PIN
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("PIN:"), gbc);

        gbc.gridx = 1;
        txtPin = new JTextField(15);
        card.add(txtPin, gbc);

        // 📧 EMAIL
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        txtEmail = new JTextField(15);
        card.add(txtEmail, gbc);

        // 🔵 BUTTON
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        btnSave = new JButton("Save Entry");
        btnSave.setBackground(new Color(0, 102, 204));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnSave.setFont(new Font("Arial", Font.BOLD, 14));
        btnSave.setPreferredSize(new Dimension(200, 40));

        card.add(btnSave, gbc);

        mainPanel.add(card);
        add(mainPanel);

        btnSave.addActionListener(e -> saveEntry());

        setVisible(true);
    }

    // 🔥 SAVE ENTRY + EMAIL
    public void saveEntry() {

        String vehicleNo = txtVehicle.getText();
        String owner = txtOwner.getText();
        String mobile = txtMobile.getText();
        String type = txtType.getText();
        String pin = txtPin.getText();
        String email = txtEmail.getText();

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/parking_db", "root", "coco9897"
            );

            String sql = "INSERT INTO vehicles(vehicle_no, owner_name, mobile, type, pin, email, status) VALUES (?, ?, ?, ?, ?, ?, 'IN')";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, vehicleNo);
            ps.setString(2, owner);
            ps.setString(3, mobile);
            ps.setString(4, type);
            ps.setString(5, pin);
            ps.setString(6, email);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Vehicle Entered Successfully");

            EmailSender.sendEmail(
                email,
                "Vehicle Entry",
                "Hello " + owner + ",\n\nYour vehicle " + vehicleNo + " has entered parking."
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new EntryGate();
    }
}