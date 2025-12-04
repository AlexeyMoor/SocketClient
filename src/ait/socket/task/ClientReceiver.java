package ait.socket.task;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.SocketException;

public class ClientReceiver implements Runnable {
    private final Socket socket;

    public ClientReceiver(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (BufferedReader socketReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));) {
            String response;
            while ((response = socketReader.readLine()) != null) {
                System.out.println(response);
            }
        } catch (SocketException e) {
            System.out.println("You have been disconnected from the server: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error reading from server: " + e.getMessage());
        }
    }
}
