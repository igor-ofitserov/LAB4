package tcpWork.client;

import tcpWork.data.MetroCard;
import tcpWork.data.User;
import tcpWork.operations.*;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class Client {
    private String host;
    private int port;

    public Client(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public void runClient() {
        try (Socket socket = new Socket(host, port);
             ObjectOutputStream os = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream is = new ObjectInputStream(socket.getInputStream())) {

            // 1. Додаємо картку
            User u1 = new User("Igor", "Ofitserov", "M", "10.05.2005");
            MetroCard card1 = new MetroCard("0001", u1, "KhNU", 50.0);
            sendOperation(os, is, new AddMetroCardOperation(card1));

            // 2. Поповнюємо рахунок
            sendOperation(os, is, new AddMoneyOperation("0001", 150.0));

            // 3. Отримуємо XML
            sendOperation(os, is, new ExportToXmlOperation());

            // 4. Закриваємо з'єднання
            os.writeObject("STOP");
            System.out.println("Server response: " + is.readObject());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendOperation(ObjectOutputStream os, ObjectInputStream is, CardOperation op) throws Exception {
        os.writeObject(op);
        os.flush();
        String response = (String) is.readObject();
        System.out.println(">>> " + response);
    }

    public static void main(String[] args) {
        new Client("localhost", 7891).runClient();
    }
}