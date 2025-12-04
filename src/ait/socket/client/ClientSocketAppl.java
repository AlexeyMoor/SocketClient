package ait.socket.client;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClientSocketAppl {
    public static void main(String[] args) {
        String serverIP = "127.0.0.1"; // = localhost
        int serverPort = 9000;
        try (Socket socket = new Socket(serverIP, serverPort)) { // create socket and connect to server 'to handshake'
            InputStream inputStream = socket.getInputStream(); // получаем входящий поток данных от сервера
            OutputStream outputStream = socket.getOutputStream(); // для получения исходящего потока данных к серверу
            PrintWriter socketWriter = new PrintWriter(outputStream); // обертка для удобной отправки текстовых данных
            BufferedReader socketReader = new BufferedReader(new InputStreamReader(inputStream)); // обертка для удобного чтения текстовых данных
            Scanner consoleScanner = new Scanner(System.in); // для чтения данных с консоли
            System.out.print("Enter your message, or 'exit' to quit: ");
            String message = consoleScanner.nextLine();
            while (!"exit".equalsIgnoreCase(message)) {
                socketWriter.println(message); // отправляем сообщение на сервер
                socketWriter.flush(); // заставляем поток выдать данные немедленно
                String response = socketReader.readLine(); // читаем ответ от сервера (ожидаем пока сервер пришлет ответ)
                System.out.println("Server response: " + response); // выводим ответ сервера на консоль
                System.out.print("Enter your message, or 'exit' to quit: ");
                message = consoleScanner.nextLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
