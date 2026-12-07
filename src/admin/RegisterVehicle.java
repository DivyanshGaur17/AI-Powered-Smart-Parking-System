package admin;

import javax.swing.*;
import database.DBConnection;
import java.sql.*;

public class RegisterVehicle extends JFrame {

    public RegisterVehicle() {
        setTitle("Register Vehicle");
        setSize(400, 350);

        // ✅ FIX: Use GridLayout (auto alignment)
        setLayout(new java.awt.GridLayout(6,2,10,10));

        JTextField vehicle = new JTextField();
        JTextField owner = new JTextField();
        JTextField mobile = new JTextField();
        JTextField type = new JTextField();
        JTextField pin = new JTextField();

        JButton registerBtn = new JButton("Register");

        // ✅ Labels + Fields (IMPORTANT)
        add(new JLabel("Vehicle No:"));
        add(vehicle);

        add(new JLabel("Owner Name:"));
        add(owner);

        add(new JLabel("Mobile:"));
        add(mobile);

        add(new JLabel("Vehicle Type:"));
        add(type);

        add(new JLabel("PIN:"));
        add(pin);

        add(new JLabel()); // empty space
        add(registerBtn);

        // ✅ Button Logic
        registerBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO vehicles(vehicle_no, owner, mobile, type, pin) VALUES (?,?,?,?,?)"
                );

                ps.setString(1, vehicle.getText());
                ps.setString(2, owner.getText());
                ps.setString(3, mobile.getText());
                ps.setString(4, type.getText());
                ps.setString(5, pin.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Vehicle Registered Successfully!");

                // Clear fields
                vehicle.setText("");
                owner.setText("");
                mobile.setText("");
                type.setText("");
                pin.setText("");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}