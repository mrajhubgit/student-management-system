
package com.anuj.studentmanagement;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailService {

    public static boolean sendOTP(String recipientEmail, String otp) {

        final String senderEmail = System.getenv("APP_EMAIL");
        final String appPassword = System.getenv("APP_EMAIL_PASSWORD");

        if (senderEmail == null || appPassword == null) {
            System.out.println("Email environment variables are missing.");
            return false;
        }

        Properties properties = new Properties();

        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(properties,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(senderEmail, appPassword);
                    }
                });

        try {
            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(senderEmail));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(recipientEmail)
            );

            message.setSubject("Student Management System - OTP Verification");

            message.setText(
                    "Your password reset verification code is: " + otp
                    + "\n\nThis code expires in 5 minutes."
                    + "\nIf you did not request this, ignore this email."
            );

            Transport.send(message);

            return true;

        } catch (MessagingException e) {
            System.out.println("Email sending error: " + e.getMessage());
            return false;
        }
    }
}

