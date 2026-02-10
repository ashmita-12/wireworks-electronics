package com.shashi.utility;

public class TestMailMessage {
    public static void main(String[] args) {
        String email = "anushkalimbu73@gmail.com";
        String name = "Test User";

        System.out.println("Testing Registration Success Email:");
        MailMessage.registrationSuccess(email, name);

        System.out.println("\nTesting Transaction Success Email:");
        MailMessage.transactionSuccess(email, name, "TRX123", 500.00);

        System.out.println("\nTesting Order Shipped Email:");
        MailMessage.orderShipped(email, name, "ORD456", 750.00);

        System.out.println("\nTesting Product Available Email:");
        MailMessage.productAvailableNow(email, name, "Smartphone", "PRD789");

        System.out.println("\nTesting Custom Message:");
        String htmlMessage = "<html><body><h2>Test Message</h2><p>This is a test message.</p></body></html>";
        String result = MailMessage.sendMessage(email, "Test Custom Message", htmlMessage);
        System.out.println("Custom Message Result: " + result);
    }
}
