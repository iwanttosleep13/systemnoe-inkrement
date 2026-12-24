import java.io.*;
import java.net.*;
import java.net.Socket;

public class Server {
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(8080)) {
            System.out.println("сервер запущен");
            while (true) {
                Socket socket = server.accept();
                new Thread(() -> increment(socket)).start();
            }
        }
    }

    static void increment(Socket socket) {
        try (socket;
             InputStream in = socket.getInputStream();
             OutputStream out = socket.getOutputStream()) {
            int number;
            while ((number = in.read()) != -1) {
                System.out.println("получено: " + number);
                number++;
                out.write(number);
                out.flush();
                if (number >= 10) break;
            }
        } catch (IOException e) {
            System.out.println("клиент отключился");
        }
    }
}

class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8080);
             InputStream in = socket.getInputStream();
             OutputStream out = socket.getOutputStream()) {
            int number = 1;
            while (number < 10) {
                out.write(number);
                out.flush();
                System.out.println("отправлено серверу: " + number);
                number = in.read();
                if (number == -1) break;
                System.out.println("прислал сервер: " + number);
            }
        } catch (IOException e) {
            System.out.println("ошибка соединения: " + e.getMessage());
        }
    }
}
