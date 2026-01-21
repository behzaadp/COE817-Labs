package com.mycompany.lab1;

import java.io.*;
import java.net.*;

public class Project1Server {
    public static void main(String[] args) {
        int port = 5000; // Arbitrary port number
        System.out.println("Project 1 Server (Single Client) started on port " + port);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            // Wait for a client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String encryptedInput;
            while ((encryptedInput = in.readLine()) != null) {
                // 1. Display received encrypted message 
                System.out.println("Received (Encrypted): " + encryptedInput);

                // 2. Decrypt message 
                String decryptedQuestion = VigenereCipher.decrypt(encryptedInput);
                System.out.println("Decrypted Question: " + decryptedQuestion);

                // 3. Determine Answer (Siri Logic) 
                String answer = getSiriAnswer(decryptedQuestion);

                // 4. Encrypt Answer before sending 
                String encryptedAnswer = VigenereCipher.encrypt(answer);
                out.println(encryptedAnswer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Shared logic for determining answers
    public static String getSiriAnswer(String question) {
        question = question.trim().toUpperCase();
        if (question.contains("WHO CREATED YOU")) return "I was created by Apple.";
        if (question.contains("WHAT DOES SIRI MEAN")) return "victory and beautiful";
        if (question.contains("ROBOT")) return "I am a virtual assistant.";
        if (question.contains("BYE")) return "Goodbye!";
        return "I do not understand that question.";
    }
}
