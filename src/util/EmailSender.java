package util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailSender {

    // 🔥 CHANGE THESE DETAILS
    private static final String FROM_EMAIL = "smartparkingsystem.002@gmail.com";
    private static final String APP_PASSWORD = "pdngudjqyxnkxeax";

    public static void sendEmail(String toEmail, String subject, String messageText) {

        // 🔧 SMTP CONFIGURATION (GMAIL)
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        // 🔐 AUTHENTICATION
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, APP_PASSWORD);
            }
        });

        try {
            // 📧 CREATE MESSAGE
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(toEmail)
            );
            message.setSubject(subject);
            message.setText(messageText);

            // 🚀 SEND EMAIL
            Transport.send(message);

            System.out.println("✅ Email Sent Successfully to " + toEmail);

        } catch (Exception e) {
            System.out.println("❌ Email Failed");
            e.printStackTrace();
        }
    }
}