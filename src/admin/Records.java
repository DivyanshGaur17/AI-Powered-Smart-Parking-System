package admin;

import database.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class Records extends JFrame {

    JTable table;
    JLabel slotLabel;

    int totalSlots = 50; // total parking slots

    public Records() {
        setTitle("Parking Records");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Table
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        slotLabel = new JLabel();
        bottomPanel.add(slotLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        loadRecords();
        updateSlots();

        setVisible(true);
    }

    private void loadRecords() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT vehicle_no, owner_name, entry_time, exit_time, status FROM vehicles";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = new DefaultTableModel();
            model.setColumnIdentifiers(new String[]{
                "Vehicle No", "Owner", "Entry Time", "Exit Time", "Status"
            });

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("vehicle_no"),
                    rs.getString("owner_name"),
                    rs.getString("entry_time"),
                    rs.getString("exit_time"),
                    rs.getString("status")
                });
            }

            table.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateSlots() {
        try {
            Connection con = DBConnection.getConnection();

            // Count vehicles inside
            String query = "SELECT COUNT(*) FROM vehicles WHERE status='IN'";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            int occupied = 0;
            if (rs.next()) {
                occupied = rs.getInt(1);
            }

            int available = totalSlots - occupied;

            slotLabel.setText("Available Slots: " + available + " / " + totalSlots);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}