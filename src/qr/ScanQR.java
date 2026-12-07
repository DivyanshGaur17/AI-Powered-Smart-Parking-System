package qr;

import com.github.sarxos.webcam.Webcam;
import com.google.zxing.*;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;

import database.DBConnection;
import util.EmailSender;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.sql.*;
import java.awt.Dimension;

public class ScanQR extends JFrame implements Runnable {

    private Webcam webcam;
    private JLabel cameraPanel;
    private JButton scanBtn;

    private volatile boolean running = false;

    public ScanQR() {

        setTitle("SCAN QR");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ✅ Ensure camera closes on window close
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                stopCamera();
            }
        });

        JLabel title = new JLabel("SCAN QR", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));

        JTextField vehicleField = new JTextField();
        JTextField pinField = new JTextField();

        centerPanel.add(new JLabel("Vehicle No:"));
        centerPanel.add(vehicleField);
        centerPanel.add(Box.createVerticalStrut(10));

        centerPanel.add(new JLabel("Enter PIN:"));
        centerPanel.add(pinField);
        centerPanel.add(Box.createVerticalStrut(20));

        scanBtn = new JButton("Scan QR");
        scanBtn.setBackground(new Color(0, 102, 204));
        scanBtn.setForeground(Color.WHITE);
        scanBtn.setFocusPainted(false);

        centerPanel.add(scanBtn);

        add(centerPanel, BorderLayout.CENTER);

        cameraPanel = new JLabel();
        cameraPanel.setPreferredSize(new Dimension(600, 300));
        cameraPanel.setHorizontalAlignment(JLabel.CENTER);
        cameraPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        add(cameraPanel, BorderLayout.SOUTH);

        scanBtn.addActionListener(e -> startCamera());

        setVisible(true);
    }

    private void startCamera() {

        scanBtn.setEnabled(false);

        webcam = Webcam.getDefault();
        webcam.setViewSize(new Dimension(640, 480));
        webcam.open();

        running = true;

        new Thread(this).start();
    }

    @Override
    public void run() {

        MultiFormatReader reader = new MultiFormatReader();

        while (running) {
            try {
                BufferedImage image = webcam.getImage();

                if (image == null) continue;

                cameraPanel.setIcon(new ImageIcon(image));

                LuminanceSource source = new BufferedImageLuminanceSource(image);
                BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));

                Result result = null;

                try {
                    result = reader.decode(bitmap);
                } catch (NotFoundException e) {
                    continue;
                }

                if (result != null) {
                    String qrText = result.getText();
                    System.out.println("QR: " + qrText);

                    processExit(qrText);

                    stopCamera();
                    scanBtn.setEnabled(true);

                    JOptionPane.showMessageDialog(this, "QR Scanned Successfully!");
                    break;
                }

                Thread.sleep(100);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // ✅ SAFE CAMERA STOP
    private void stopCamera() {
        running = false;

        try {
            if (webcam != null && webcam.isOpen()) {
                webcam.close();
                System.out.println("📷 Webcam Closed");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ ENSURE CAMERA CLOSE ON DISPOSE
    @Override
    public void dispose() {
        stopCamera();
        super.dispose();
    }

    private void processExit(String qrText) {

        try {
            String[] data = qrText.split("\\|");
            String vehicleNo = data[0];

            Connection con = DBConnection.getConnection();

            String findSql = "SELECT * FROM vehicles WHERE vehicle_no=? AND status='IN' ORDER BY id DESC LIMIT 1";
            PreparedStatement psFind = con.prepareStatement(findSql);
            psFind.setString(1, vehicleNo);

            ResultSet dbRs = psFind.executeQuery();

            if (dbRs.next()) {

                String email = dbRs.getString("email");
                String owner = dbRs.getString("owner_name");

                String updateSql = "UPDATE vehicles SET status='OUT', exit_time=NOW() WHERE id=?";
                PreparedStatement psUpdate = con.prepareStatement(updateSql);
                psUpdate.setInt(1, dbRs.getInt("id"));

                psUpdate.executeUpdate();

                if (email != null && !email.isEmpty()) {
                    EmailSender.sendEmail(
                            email,
                            "Vehicle Exit",
                            "Hello " + owner + ",\nYour vehicle " + vehicleNo + " exited."
                    );
                }

                JOptionPane.showMessageDialog(this, "Vehicle Exit Successful");

            } else {
                JOptionPane.showMessageDialog(this, "No active entry found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ScanQR();
    }
}