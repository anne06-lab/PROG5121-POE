package com.mycompany.chatapp;

import java.util.Scanner;
import java.util.ArrayList;

public class Chatapp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Message> sentMessages = new ArrayList<>();

        // ================= LOGIN =================
        Login login = new Login();

        login.registerUser(sc);

        if (!login.loginUser(sc)) {
            System.out.println("Login failed.");
            return;
        }

        System.out.println("Welcome to QuickChat.");

        // ================= MESSAGE LIMIT =================
        System.out.println("How many messages?");
        int limit = sc.nextInt();
        sc.nextLine();

        int totalSent = 0;

        // ================= MENU =================
        while (true) {

            System.out.println("\n1) Send Messages");
            System.out.println("2) Show Sent Messages");
            System.out.println("3) Quit");

            int choice = sc.nextInt();
            sc.nextLine();

            // ================= SEND =================
            if (choice == 1) {

                if (totalSent >= limit) {
                    System.out.println("Message limit reached.");
                    continue;
                }

                System.out.println("Recipient:");
                String recipient = sc.nextLine();

                System.out.println("Message:");
                String text = sc.nextLine();

                Message msg = new Message(totalSent, recipient, text);

                if (!msg.checkMessageLength()) {
                    continue;
                }

                System.out.println(msg.checkRecipientCell());

                System.out.println("\n1) Send");
                System.out.println("2) Discard");
                System.out.println("3) Store");

                int action = sc.nextInt();
                sc.nextLine();

                System.out.println(msg.sentMessage(action));

                if (action == 1) {
                    totalSent++;
                    sentMessages.add(msg);   // ✅ STORED HERE
                    msg.printMessage();
                }

                if (action == 3) {
                    MessageStore.saveToJSON(msg);
                }

            }

            // ================= SHOW MESSAGES ✅ FIXED =================
            else if (choice == 2) {

                if (sentMessages.isEmpty()) {
                    System.out.println("No messages sent yet.");
                } else {
                    System.out.println("\n=== SENT MESSAGES ===");

                    for (Message m : sentMessages) {
                        m.printMessage();
                        System.out.println("----------------------");
                    }
                }

            }

            // ================= QUIT =================
            else if (choice == 3) {
                break;
            }

            else {
                System.out.println("Invalid option.");
            }
        }

        System.out.println("Total messages sent: " + totalSent);
    }
}