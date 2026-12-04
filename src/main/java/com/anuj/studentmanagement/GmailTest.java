package com.anuj.studentmanagement;

import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.Authenticator;
import jakarta.mail.PasswordAuthentication;
import java.util.Properties;

public class GmailTest {

    public static void main(String[] args) {

        String email = System.getenv("APP_EMAIL");
        String password = System.getenv("APP_EMAIL_PASSWORD");

        if (email == null || password == null) {
            System.out.println("Credentials are missing!");
            return;
        }

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(
            props,
            new Authenticator() {
                protected PasswordAuthentication
                getPasswordAuthentication() {
                    return new PasswordAuthentication(email, password);
                }
            }
        );

        try {
            Transport transport = session.getTransport("smtp");
            transport.connect("smtp.gmail.com", email, password);

            System.out.println("SUCCESS: Gmail authentication works!");

            transport.close();

        } catch (Exception e) {
            System.out.println("FAILED: Gmail authentication unsuccessful.");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
