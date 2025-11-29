package org.programming.utkarsh;

import java.io.*;
import java.net.Socket;

public class ServerWorker implements Runnable {

    private Socket clientSocket;

    // The Constructor accepts the specific connection for this worker
    public ServerWorker(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        // This 'run' method is what happens in the background thread.
        // It contains the EXACT conversation logic you had in your old server.

        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            String request;

            // The Chat Loop
            while ((request = in.readLine()) != null) {
                if (request.equalsIgnoreCase("exit")) {
                    break;
                }

                System.out.println("Worker Thread " + Thread.currentThread().getId() + " received: " + request);
                out.println("Echo from Server Worker: " + request);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // Clean up when the loop ends
            try {
                System.out.println("Worker closing connection.");
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}