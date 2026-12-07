package chatbot;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ParkingChatBot extends JFrame {

    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;

    public ParkingChatBot() {

        setTitle("SPS Chat Assistant");
        setSize(600, 500);
        setLocationRelativeTo(null);

        // Dashboard close नहीं होगा
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(
                new Color(245, 247, 250)
        );

        setLayout(new BorderLayout());

        // ---------------- HEADER ----------------

        JPanel headerPanel = new JPanel();

        headerPanel.setBackground(Color.WHITE);

        headerPanel.setBorder(
                new EmptyBorder(20, 10, 15, 10)
        );

        JLabel heading =
                new JLabel("SPS CHAT ASSISTANT");

        heading.setFont(
                new Font("SansSerif", Font.BOLD, 22)
        );

        heading.setForeground(
                new Color(40, 40, 40)
        );

        headerPanel.add(heading);

        add(headerPanel, BorderLayout.NORTH);


        // ---------------- CHAT AREA ----------------

        chatArea = new JTextArea();

        chatArea.setEditable(false);

        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        chatArea.setFont(
                new Font("SansSerif", Font.PLAIN, 15)
        );

        chatArea.setBackground(
                new Color(250, 250, 250)
        );

        chatArea.setBorder(
                new EmptyBorder(15, 15, 15, 15)
        );

        JScrollPane scrollPane =
                new JScrollPane(chatArea);

        add(scrollPane, BorderLayout.CENTER);


        // ---------------- BOTTOM ----------------

        JPanel bottomPanel =
                new JPanel(new BorderLayout(10, 0));

        bottomPanel.setBackground(Color.WHITE);

        bottomPanel.setBorder(
                new EmptyBorder(15, 15, 15, 15)
        );

        messageField = new JTextField();

        messageField.setFont(
                new Font("SansSerif", Font.PLAIN, 14)
        );

        sendButton =
                new JButton("SEND");

        sendButton.setBackground(
                new Color(0, 140, 200)
        );

        sendButton.setForeground(Color.WHITE);

        sendButton.setFocusPainted(false);

        bottomPanel.add(
                messageField,
                BorderLayout.CENTER
        );

        bottomPanel.add(
                sendButton,
                BorderLayout.EAST
        );

        add(bottomPanel, BorderLayout.SOUTH);


        // ---------------- EVENTS ----------------

        sendButton.addActionListener(
                e -> sendMessage()
        );

        // Enter दबाने पर भी message send होगा
        messageField.addActionListener(
                e -> sendMessage()
        );


        // Starting message
        botMessage(
                "Hello! I am the Smart Parking System Assistant. "
                + "How can I help you?"
        );
    }


    // ==================================================
    // SEND MESSAGE
    // ==================================================

    private void sendMessage() {

        String message =
                messageField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        userMessage(message);

        messageField.setText("");

        String reply =
                getBotReply(message);

        botMessage(reply);
    }


    // ==================================================
    // CHATBOT LOGIC
    // ==================================================

    private String getBotReply(String message) {

        String text =
                message.toLowerCase().trim();


        // HELLO
        if (text.contains("hello")
                || text.equals("hi")
                || text.contains("hey")) {

            return "Hello! Welcome to Smart Parking System.";
        }


        // ENTRY
        if (text.contains("entered")
                || text.contains("entry")
                || text.contains("enter")) {

            return "Hello! Your vehicle entry message has been received.";
        }


        // EXIT
        if (text.contains("exit")
                || text.contains("out")) {

            return "Your vehicle exit message has been received.";
        }


        // PARKING
        if (text.contains("parking")) {

            return "Welcome to Smart Parking System. "
                    + "How can I assist you regarding parking?";
        }


        // THANK YOU
        if (text.contains("thank")) {

            return "You're welcome! Happy to help.";
        }


        // BYE
        if (text.contains("bye")) {

            return "Goodbye! Have a safe journey.";
        }


        // DEFAULT RESPONSE
        return "Hello! You said: \"" + message + "\"";
    }


    // ==================================================
    // DISPLAY USER MESSAGE
    // ==================================================

    private void userMessage(String message) {

        chatArea.append(
                "\nYou:\n"
                + message
                + "\n"
        );

        scrollToBottom();
    }


    // ==================================================
    // DISPLAY BOT MESSAGE
    // ==================================================

    private void botMessage(String message) {

        chatArea.append(
                "\nSPS Assistant:\n"
                + message
                + "\n"
        );

        scrollToBottom();
    }


    private void scrollToBottom() {

        chatArea.setCaretPosition(
                chatArea.getDocument().getLength()
        );
    }


    // ==================================================
    // RUN DIRECTLY FOR TESTING
    // ==================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new ParkingChatBot()
                    .setVisible(true);

        });
    }
}