package com.mycompany.mychatapp;

import java.util.*;

public class Mychatapp {

    static ArrayList<Message> sentMessages = new ArrayList<>();
    static ArrayList<Message> storedMessages = new ArrayList<>();
    static ArrayList<Message> disregardedMessages = new ArrayList<>();
    static ArrayList<String> messageHashes = new ArrayList<>();
    static ArrayList<String> messageIDs = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Login login = new Login();

        login.registerUser(sc);

        if (!login.loginUser(sc)) {
            System.out.println("Login failed.");
            return;
        }

        System.out.println("Welcome to Mychatapp");

        System.out.println("Enter number of messages:");
        int limit = sc.nextInt();
        sc.nextLine();

        int totalSent = 0;

        while (true) {

            System.out.println("\n1) Send Messages");
            System.out.println("2) Show Sent Messages");
            System.out.println("3) Quit");
            System.out.println("4) Stored Messages");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                if (totalSent >= limit) {
                    System.out.println("Limit reached");
                    continue;
                }

                System.out.println("Recipient:");
                String recipient = sc.nextLine();

                System.out.println("Message:");
                String text = sc.nextLine();

                Message msg = new Message(totalSent, recipient, text);

                if (!msg.checkMessageLength()) continue;

                System.out.println(msg.checkRecipientCell());

                System.out.println("1 Send\n2 Discard\n3 Store");
                int action = sc.nextInt();
                sc.nextLine();

                if (action == 1) {
                    sentMessages.add(msg);
                    messageHashes.add(msg.createMessageHash());
                    messageIDs.add(msg.getMessageID());
                    totalSent++;

                    System.out.println("Message sent");
                }

                else if (action == 2) {
                    disregardedMessages.add(msg);
                    System.out.println("Message discarded");
                }

                else if (action == 3) {
                    storedMessages.add(msg);
                    messageHashes.add(msg.createMessageHash());
                    messageIDs.add(msg.getMessageID());

                    MessageStore.saveToJSON(msg);
                    System.out.println("Message stored");
                }
            }

            else if (choice == 2) {
                for (Message m : sentMessages)
                    System.out.println(m.getMessage());
            }

            else if (choice == 4) {
                storedMenu(sc);
            }

            else if (choice == 3) {
                break;
            }
        }
    }

    public static void storedMenu(Scanner sc) {

        int option;

        do {
            System.out.println("\nStored Menu");
            System.out.println("1 View Stored");
            System.out.println("2 Longest Message");
            System.out.println("3 Search by ID");
            System.out.println("4 Search by Recipient");
            System.out.println("5 Delete by Hash");
            System.out.println("6 Report");
            System.out.println("0 Back");

            option = sc.nextInt();
            sc.nextLine();

            if (option == 1) {
                for (Message m : storedMessages)
                    System.out.println(m.getMessage());
            }

            if (option == 2 && !storedMessages.isEmpty()) {
                Message longest = storedMessages.get(0);
                for (Message m : storedMessages)
                    if (m.getMessage().length() > longest.getMessage().length())
                        longest = m;
                System.out.println(longest.getMessage());
            }
        } while (option != 0);
    }
}