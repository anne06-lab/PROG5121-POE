package com.mycompany.chatapp;

import java.io.FileWriter;
import java.io.IOException;

public class MessageStore {

    public static void saveToJSON(Message m) {

        try (FileWriter writer = new FileWriter("messages.json", true)) {

            writer.write("{\n");
            writer.write("\"MessageID\":\"" + m.getMessageID() + "\",\n");
            writer.write("\"Recipient\":\"" + m.getRecipient() + "\",\n");
            writer.write("\"Message\":\"" + m.getMessage() + "\"\n");
            writer.write("}\n\n");

        } catch (IOException e) {
            System.out.println("Error saving message.");
        }
    }
}