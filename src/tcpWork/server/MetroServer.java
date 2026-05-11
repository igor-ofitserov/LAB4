package tcpWork.server;

import tcpWork.data.MetroCardBank;
import tcpWork.operations.CardOperation;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class MetroServer extends Thread {
    private MetroCardBank bank;
    private int port;

    public MetroServer(int port) {
        this.bank = new MetroCardBank();
        this.port = port;
    }

    @Override
    public void run() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Metro Server started on port " + port);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected.");
                new ClientHandler(bank, clientSocket).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new MetroServer(7891).start();
    }
}

class ClientHandler extends Thread {
    private MetroCardBank bank;
    private Socket socket;

    public ClientHandler(MetroCardBank bank, Socket socket) {
        this.bank = bank;
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                ObjectOutputStream os = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream is = new ObjectInputStream(socket.getInputStream())
        ) {
            while (true) {
                Object obj = is.readObject();
                if (obj instanceof String && obj.equals("STOP")) {
                    os.writeObject("Connection closed.");
                    break;
                }

                // Виконання будь-якої команди без if-else!
                if (obj instanceof CardOperation) {
                    CardOperation operation = (CardOperation) obj;
                    String response = operation.execute(bank);
                    os.writeObject(response);
                    os.flush();
                }
            }
        } catch (EOFException e) {
            System.out.println("Client disconnected.");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { socket.close(); } catch (IOException e) {}
        }
    }
}