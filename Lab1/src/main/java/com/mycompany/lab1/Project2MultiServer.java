package com.mycompany.lab1;

import java.io.*;
import java.net.*;

public class Project2MultiServer {
    public static void main(String[] args) {
        int port = 5000;
        System.out.println("Project 2 Server (Multi-Client) started on port " + port);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                // Accept connection
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: " + clientSocket);

                // Create a new thread for this client 
                ClientHandler clientThread = new ClientHandler(clientSocket);
                new Thread(clientThread).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Inner class to handle each client individually
    private static class ClientHandler implements Runnable {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            ) {
                String encryptedInput;
                while ((encryptedInput = in.readLine()) != null) {
                    // Logic is identical to Project 1, but running in its own thread
                    System.out.println("[" + socket + "] Encrypted Msg: " + encryptedInput);

                    String decryptedQuestion = VigenereCipher.decrypt(encryptedInput);
                    
                    // Reusing logic from Project 1 logic 
                    // (You can copy the getSiriAnswer method here or make it public static in another class)
                    String answer = Project1Server.getSiriAnswer(decryptedQuestion);

                    String encryptedAnswer = VigenereCipher.encrypt(answer);
                    out.println(encryptedAnswer);
                }
            } catch (IOException e) {
                System.out.println("Client disconnected: " + socket);
            }
        }
    }
}