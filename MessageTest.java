/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;

/**
 *
 * @author Tiara
 */


public class MessageTest {

    public static void main(String[] args) {

        Message m1 = new Message(0, "+27718693002",
                "Hi Mike, can you join us for dinner tonight?");

        System.out.println(m1.checkMessageLength());
        System.out.println(m1.checkRecipientCell());
        System.out.println("Hash: " + m1.createMessageHash());

        Message m2 = new Message(1, "08575975889",
                "Hi Keegan, did you receive the payment?");

        System.out.println(m2.checkRecipientCell());

        System.out.println(m1.sentMessage(1));
        System.out.println(m2.sentMessage(2));
        System.out.println(m1.sentMessage(3));
    }
}
