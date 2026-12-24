import java.io.*;
import java.net.*;

public class Server {
    static int counter = 0;
    static synchronized int add() {
        counter++;
        return counter;
    }

    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("сервер запущен");
        while (true) {
            Socket socket = server.accept();
            new Thread(() -> handle(socket)).start();
        }
    }

    static void handle(Socket socket) {
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            String command;
            while ((command = in.readLine()) != null) {
                if (command.equals("inc")) out.println(add());
                else out.println("неизвестная команда");
            }
        } catch (IOException e) {
            System.out.println("клиент отключился");
        }
    }
}
