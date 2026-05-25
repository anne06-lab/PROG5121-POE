package com.mycompany.chatapp;

import java.util.Random;

public class Message {

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;

    public Message(int messageNumber, String recipient, String message) {

        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message;
        this.messageID = generateID();
    }

    private String generateID() {
        Random r = new Random();
        return String.valueOf(1000000000L + Math.abs(r.nextLong() % 9000000000L));
    }

    public boolean checkMessageLength() {

        if (message.length() <= 250) {
            System.out.println("Message ready to send.");
            return true;
        }

        System.out.println("Message exceeds 250 characters by " + (message.length() - 250));
        return false;
    }

    public String checkRecipientCell() {

        if (recipient.startsWith("+") && recipient.length() <= 13) {
            return "Cell phone number successfully captured.";
        }

        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    public String createMessageHash() {

        String firstTwo = messageID.substring(0, 2);
        String[] words = message.split(" ");

        return (firstTwo + ":" + messageNumber + ":" +
                words[0] + words[words.length - 1]).toUpperCase();
    }

    public String sentMessage(int option) {

        if (option == 1) return "Message successfully sent.";
        if (option == 2) return "Press 0 to delete the message.";
        if (option == 3) return "Message successfully stored.";

        return "Invalid option.";
    }

    public void printMessage() {

        System.out.println("\nMessage ID: " + messageID);
        System.out.println("Message Hash: " + createMessageHash());
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }

    public String getMessageID() {
        return messageID;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }
}