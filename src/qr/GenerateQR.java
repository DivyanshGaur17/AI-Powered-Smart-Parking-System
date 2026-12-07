package qr;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import com.google.zxing.*;
import com.google.zxing.client.j2se.*;
import com.google.zxing.common.BitMatrix;
import java.io.File;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.UUID;

import database.DBConnection;

public class GenerateQR extends JFrame {

    JTextField vehicleField, pinField;
    JButton btn;

    public GenerateQR() {

        setTitle("Generate QR");
        setSize(450, 350);
        setLocationRelativeTo(null);

        // ❗ FIX: Only close this window (not full app)
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 🌈 Main background
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 240, 240));

        // 📦 Card panel
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 🔥 Title
        JLabel title = new JLabel("GENERATE QR", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        // 🚗 Vehicle No
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("Vehicle No:"), gbc);

        gbc.gridx = 1;
        vehicleField = new JTextField(15);
        card.add(vehicleField, gbc);

        // 🔐 PIN
        gbc.gridy++;
        gbc.gridx = 0;
        card.add(new JLabel("PIN:"), gbc);

        gbc.gridx = 1;
        pinField = new JTextField(15);
        card.add(pinField, gbc);

        // 🔵 Button
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        btn = new JButton("Generate QR");
        btn.setBackground(new Color(0,102,204));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);

        card.add(btn, gbc);

        mainPanel.add(card);
        add(mainPanel);

        // 🔘 Button click
        btn.addActionListener(e -> generate());

        setVisible(true);
    }

    void generate() {
        try {
            String vehicle = vehicleField.getText().trim();
            String pin = pinField.getText().trim();

            if (vehicle.isEmpty() || pin.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter all fields");
                return;
            }

            // 🔑 UNIQUE QR DATA
            String uniqueId = UUID.randomUUID().toString();
            String qrData = vehicle + "|" + pin + "|" + uniqueId;

            // 💾 SAVE TO DATABASE
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO parking(vehicle_no, pin, qr_code, status) VALUES (?, ?, ?, 'IN')";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, vehicle);
            ps.setString(2, pin);
            ps.setString(3, qrData);
            ps.executeUpdate();

            // 🧾 GENERATE QR
            BitMatrix matrix = new MultiFormatWriter().encode(
                    qrData,
                    BarcodeFormat.QR_CODE,
                    250,
                    250
            );

            // 📁 SAVE TO YOUR DESKTOP (OneDrive)
            String desktopPath = "C:\\Users\\hp\\Desktop";
            String fileName = "qr_" + vehicle + ".png";

            Path path = new File(desktopPath + fileName).toPath();

            MatrixToImageWriter.writeToPath(matrix, "PNG", path);

            JOptionPane.showMessageDialog(this,
                    "QR Generated Successfully!\nSaved at:\n" + desktopPath + fileName);

            // 🔄 Clear fields after success
            vehicleField.setText("");
            pinField.setText("");

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error generating QR");
        }
    }

    public static void main(String[] args) {
        new GenerateQR();
    }
}