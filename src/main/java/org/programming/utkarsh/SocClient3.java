package org.programming.utkarsh;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class SocClient3 {
    public static void main(String[] args) throws IOException {
        String ip = "localhost";
        int port = 9999;
        System.out.println("Client is ready. Type 'exit' to quit.");

        try (Socket s = new Socket(ip, port)) {

            // Network Readers/Writers
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));

            // KEYBOARD Reader (System.in) <--- NEW
            BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));

            String userInput;

            // --- THE LOOP STARTS HERE ---
            // "stdIn.readLine()" pauses until you type in the console and hit Enter.
            while ((userInput = stdIn.readLine()) != null) {

                // 1. Send to Server
                out.println(userInput);

                // Stop condition
                if (userInput.equalsIgnoreCase("exit")) {
                    break;
                }

                // 2. Read Reply from Server
                String response = in.readLine();
                System.out.println("Server replied: " + response);
            }
            // --- THE LOOP ENDS HERE ---
        }
        System.out.println("Connection Closed.");
    }
}