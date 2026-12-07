package parking;

import util.EmailSender;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;

public class ExitGate extends JFrame {

    JTextField txtVehicle, txtPin;
    JButton btnExit;

    public ExitGate() {

        setTitle("Exit Gate");
        setSize(500, 350);
        setLocationRelativeTo(null); // center screen
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 🌈 MAIN BACKGROUND
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 240, 240));

        // 📦 CARD PANEL (CENTER BOX)
        JPanel card = new JPanel();
        card.setLayout(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 🔥 TITLE
        JLabel title = new JLabel("EXIT GATE", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.DARK_GRAY);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        // 🚗 VEHICLE FIELD
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Vehicle No:"), gbc);

        gbc.gridx = 1;
        txtVehicle = new JTextField(15);
        txtVehicle.setFont(new Font("Arial", Font.PLAIN, 14));
        card.add(txtVehicle, gbc);

        // 🔐 PIN FIELD
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Enter PIN:"), gbc);

        gbc.gridx = 1;
        txtPin = new JTextField(15);
        txtPin.setFont(new Font("Arial", Font.PLAIN, 14));
        card.add(txtPin, gbc);

        // 🔵 BUTTON
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        btnExit = new JButton("Exit Vehicle");
        btnExit.setBackground(new Color(0, 102, 204));
        btnExit.setForeground(Color.WHITE);
        btnExit.setFocusPainted(false);
        btnExit.setFont(new Font("Arial", Font.BOLD, 14));
        btnExit.setPreferredSize(new Dimension(200, 40));

        card.add(btnExit, gbc);

        mainPanel.add(card);
        add(mainPanel);

        btnExit.addActionListener(e -> exitVehicle());

        setVisible(true);
    }

    // 🔥 EXIT WITH PIN + EMAIL
    public void exitVehicle() {

        String vehicleNo = txtVehicle.getText();
        String pin = txtPin.getText();

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/parking_db", "root", "coco9897"
            );

            String checkSql = "SELECT * FROM vehicles WHERE vehicle_no=? AND pin=? AND status='IN'";
            PreparedStatement ps1 = con.prepareStatement(checkSql);

            ps1.setString(1, vehicleNo);
            ps1.setString(2, pin);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                String email = rs.getString("email");
                String owner = rs.getString("owner_name");

                String updateSql = "UPDATE vehicles SET exit_time=NOW(), status='OUT' WHERE vehicle_no=?";
                PreparedStatement ps2 = con.prepareStatement(updateSql);
                ps2.setString(1, vehicleNo);

                ps2.executeUpdate();

                JOptionPane.showMessageDialog(this, "Vehicle Exited Successfully");

                EmailSender.sendEmail(
                    email,
                    "Vehicle Exit",
                    "Hello " + owner + ",\n\nYour vehicle " + vehicleNo + " has exited parking."
                );

            } else {
                JOptionPane.showMessageDialog(this, "Invalid PIN or Vehicle Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ExitGate();
    }
}