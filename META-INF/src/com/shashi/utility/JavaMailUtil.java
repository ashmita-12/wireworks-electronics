package com.shashi.utility;

import java.util.Properties;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class JavaMailUtil {
	public static void sendMail(String recipientMailId) throws MessagingException {

		System.out.println("Preparing to send Mail");
		Properties properties = new Properties();
		String host = "smtp.gmail.com";
		properties.put("mail.smtp.host", host);
		properties.put("mail.transport.protocol", "smtp");
		properties.put("mail.smtp.auth", "true");
		properties.put("mail.smtp.starttls.enable", "true");
		properties.put("mail.smtp.port", "587");
		properties.put("mail.debug", "true");

		// Try to load properties from different locations
		final String[] credentials = new String[2]; // [emailId, password]
		
		try {
			// First try loading as resource bundle
			ResourceBundle rb = ResourceBundle.getBundle("application");
			credentials[0] = rb.getString("mailer.email");
			credentials[1] = rb.getString("mailer.password");
		} catch (Exception e) {
			System.out.println("Could not load properties from ResourceBundle: " + e.getMessage());
			
			// Try loading from direct file path
			try {
				Properties appProps = new Properties();
				appProps.load(JavaMailUtil.class.getClassLoader().getResourceAsStream("application.properties"));
				credentials[0] = appProps.getProperty("mailer.email");
				credentials[1] = appProps.getProperty("mailer.password");
			} catch (Exception e2) {
				System.out.println("Could not load properties from file: " + e2.getMessage());
				throw new MessagingException("Failed to load email configuration. Please check application.properties file location.");
			}
		}
		
		if (credentials[0] == null || credentials[1] == null) {
			throw new MessagingException("Email configuration is missing. Please check mailer.email and mailer.password in application.properties");
		}
		
		System.out.println("Email configured for: " + credentials[0]);

		properties.put("mail.user", credentials[0]);
		properties.put("mail.password", credentials[1]);

		final String email = credentials[0];
		final String password = credentials[1];

		Session session = Session.getInstance(properties, new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(email, password);
			}
		});

		Message message = prepareMessage(session, credentials[0], recipientMailId);

		Transport.send(message);

		System.out.println("Message Sent Successfully!");

	}

	private static Message prepareMessage(Session session, String myAccountEmail, String recipientEmail) {

		try {

			Message message = new MimeMessage(session);

			message.setFrom(new InternetAddress(myAccountEmail));
			message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail));
			message.setSubject("Welcome to Ellison Electronics");
			message.setText("Hey! " + recipientEmail + ", Thanks  for Signing Up with us!");
			return message;

		} catch (Exception exception) {
			Logger.getLogger(JavaMailUtil.class.getName()).log(Level.SEVERE, null, exception);
		}
		return null;

	}

	protected static void sendMail(String recipient, String subject, String htmlTextMessage) throws MessagingException {

		System.out.println("Preparing to send Mail");
		Properties properties = new Properties();
		String host = "smtp.gmail.com";
		
		// Debug mode
		properties.put("mail.debug", "true");
		
		// SMTP settings
		properties.put("mail.smtp.host", host);
		properties.put("mail.smtp.port", "587");
		properties.put("mail.smtp.auth", "true");
		properties.put("mail.smtp.starttls.enable", "true");
		properties.put("mail.smtp.ssl.trust", "smtp.gmail.com");
		properties.put("mail.smtp.ssl.protocols", "TLSv1.2");
		
		// Get credentials
		System.out.println("Loading email credentials...");
		
		// Try to load properties from different locations
		final String[] credentials = new String[2]; // [emailId, password]
		
		try {
			// First try loading as resource bundle
			ResourceBundle rb = ResourceBundle.getBundle("application");
			credentials[0] = rb.getString("mailer.email");
			credentials[1] = rb.getString("mailer.password");
		} catch (Exception e) {
			System.out.println("Could not load properties from ResourceBundle: " + e.getMessage());
			
			// Try loading from direct file path
			try {
				Properties appProps = new Properties();
				appProps.load(JavaMailUtil.class.getClassLoader().getResourceAsStream("application.properties"));
				credentials[0] = appProps.getProperty("mailer.email");
				credentials[1] = appProps.getProperty("mailer.password");
			} catch (Exception e2) {
				System.out.println("Could not load properties from file: " + e2.getMessage());
				throw new MessagingException("Failed to load email configuration. Please check application.properties file location.");
			}
		}
		
		if (credentials[0] == null || credentials[1] == null) {
			throw new MessagingException("Email configuration is missing. Please check mailer.email and mailer.password in application.properties");
		}
		
		System.out.println("Email configured for: " + credentials[0]);
		
		properties.put("mail.user", credentials[0]);
		properties.put("mail.password", credentials[1]);

		final String email = credentials[0];
		final String password = credentials[1];

		Session session = Session.getInstance(properties, new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(email, password);
			}
		});

		Message message = prepareMessage(session, credentials[0], recipient, subject, htmlTextMessage);

		Transport.send(message);

		System.out.println("Message Sent Successfully!");

	}

	private static Message prepareMessage(Session session, String myAccountEmail, String recipientEmail, String subject,
			String htmlTextMessage) {

		try {
			System.out.println("Preparing email message...");
			System.out.println("From: " + myAccountEmail);
			System.out.println("To: " + recipientEmail);
			System.out.println("Subject: " + subject);

			Message message = new MimeMessage(session);

			message.setFrom(new InternetAddress(myAccountEmail));
			message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail));
			message.setSubject(subject);
			message.setContent(htmlTextMessage, "text/html");
			
			System.out.println("Email message prepared successfully");
			return message;

		} catch (Exception exception) {
			System.out.println("Error preparing email message: " + exception.getMessage());
			exception.printStackTrace();
			Logger.getLogger(JavaMailUtil.class.getName()).log(Level.SEVERE, "Failed to prepare email message", exception);
		}
		return null;

	}
}
