package org.programming.utkarsh;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;

public class SocServer {
    public static void main(String[] args) throws IOException {
        int port = 9999;
        System.out.println("Multi-Threaded Server is starting...");

        try (ServerSocket ss = new ServerSocket(port)) {

            // The Manager's Loop
            while (true) {
                System.out.println("Waiting for a new client...");

                // 1. Accept the connection
                Socket s = ss.accept();
                System.out.println("New Client Connected!");

                // 2. Create a new Worker for this client
                ServerWorker worker = new ServerWorker(s);

                // 3. Start the worker in a NEW Thread
                Thread workerThread = new Thread(worker);
                workerThread.start();

                // 4. The Loop immediately goes back to 'Waiting...'
                // It does NOT wait for the chat to finish.
            }
        }
    }
}