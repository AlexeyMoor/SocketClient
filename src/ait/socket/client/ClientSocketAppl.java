package ait.socket.client;

import ait.socket.task.ClientReceiver;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClientSocketAppl {
    public static void main(String[] args) {
        String serverIp = "127.0.0.1"; // localhost
        int serverPort = 9000;
        try (Socket socket = new Socket(serverIp, serverPort);) {
            PrintWriter socketWriter = new PrintWriter(socket.getOutputStream(), true);
            Scanner consoleScanner = new Scanner(System.in);

            ClientReceiver clientReceiver = new ClientReceiver(socket);
            Thread receiverThread = new Thread(clientReceiver);
            receiverThread.setDaemon(true);
            receiverThread.start();

            System.out.print("Enter your name: ");
            String name = consoleScanner.nextLine();
            socketWriter.println(name);

            System.out.println("Enter your message, or 'exit' to quit: ");
            while (consoleScanner.hasNextLine()) {
                String message = consoleScanner.nextLine();
                socketWriter.println(message);
                if ("exit".equalsIgnoreCase(message)) {
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}