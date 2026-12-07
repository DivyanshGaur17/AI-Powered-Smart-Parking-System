package admin;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Smart Parking System");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Fullscreen + resizable
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 3, 30, 30));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        panel.setBackground(Color.WHITE);

        JButton entryBtn = createButton(" Entry", "/admin/entry.png", new Color(76,175,80));
        JButton qrGenBtn = createButton(" Generate QR", "/admin/qr.png", new Color(33,150,243));
        JButton qrScanBtn = createButton(" Scan QR", "/admin/scan.png", new Color(255,152,0));
        JButton exitBtn = createButton(" Exit", "/admin/exit.png", new Color(244,67,54));
        JButton recordBtn = createButton(" Records", "/admin/record.png", new Color(156,39,176));
        
        /*JButton chatbotBtn = createButton(
        " Chat Assistant",
        "/admin/chat.png",
        new Color(0, 150, 136));*/
        
        JButton chatbotBtn = createButton(
        " Chat Assistant",
        null,
        new Color(0, 150, 136));

        // Actions (connect your classes)
        entryBtn.addActionListener(e -> new parking.EntryGate());
        qrGenBtn.addActionListener(e -> new qr.GenerateQR());
        qrScanBtn.addActionListener(e -> new qr.ScanQR());
        exitBtn.addActionListener(e -> new parking.ExitGate());
        recordBtn.addActionListener(e -> new Records());
        
        chatbotBtn.addActionListener(e ->
        new chatbot.ParkingChatBot().setVisible(true));

        panel.add(entryBtn);
        panel.add(qrGenBtn);
        panel.add(qrScanBtn);
        panel.add(exitBtn);
        panel.add(recordBtn);
        
        panel.add(chatbotBtn);

        add(panel);
        setVisible(true);
    }

    private JButton createButton(String text, String iconPath, Color color) {
        JButton btn = new JButton(text);

        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
            Image img = icon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
            btn.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            System.out.println("Icon not found: " + iconPath);
        }

        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setHorizontalTextPosition(SwingConstants.RIGHT);
        btn.setIconTextGap(10);

        return btn;
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}