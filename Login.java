/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;
import java.util.Scanner;
/**
 *
 * @author Tiara
 */


public class Login {

    private String username;
    private String password;

    public void registerUser(Scanner sc) {

        while (true) {
            System.out.println("Create username:");
            username = sc.nextLine();

            if (username.contains("_") && username.length() <= 5) break;
        }

        while (true) {
            System.out.println("Create password:");
            password = sc.nextLine();

            boolean cap = false, num = false, special = false;

            for (char c : password.toCharArray()) {
                if (Character.isUpperCase(c)) cap = true;
                if (Character.isDigit(c)) num = true;
                if (!Character.isLetterOrDigit(c)) special = true;
            }

            if (password.length() >= 8 && cap && num && special) break;
        }
    }

    public boolean loginUser(Scanner sc) {

        System.out.println("Username:");
        String u = sc.nextLine();

        System.out.println("Password:");
        String p = sc.nextLine();

        return u.equals(username) && p.equals(password);
    }
}