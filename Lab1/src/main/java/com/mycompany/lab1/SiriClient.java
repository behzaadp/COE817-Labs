package com.mycompany.lab1;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class SiriClient {
    public static void main(String[] args) {
        String hostname = "localhost"; // 
        int port = 5000; 

        try (Socket socket = new Socket(hostname, port)) {
            System.out.println("Connected to Siri Server.");

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in);

            String userInput;
            while (true) {
                System.out.print("Ask Siri (Q): ");
                userInput = scanner.nextLine();

                if (userInput.equalsIgnoreCase("exit")) break;

                // 1. Encrypt Question 
                String encryptedQuestion = VigenereCipher.encrypt(userInput);
                out.println(encryptedQuestion);

                // 2. Receive Encrypted Answer
                String encryptedResponse = in.readLine();
                if (encryptedResponse == null) break;

                System.out.println("Server (Encrypted): " + encryptedResponse);

                // 3. Decrypt Answer 
                String decryptedResponse = VigenereCipher.decrypt(encryptedResponse);
                System.out.println("Siri says: " + decryptedResponse);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}