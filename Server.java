import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Server {
    static AtomicInteger counter = new AtomicInteger();

    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(5000)) {
            System.out.println("сервер запущен");
            while (true) {
                Socket socket = server.accept();
                new Thread(() -> handle(socket)).start();
            }
        }
    }

    static void handle(Socket socket) {
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            String command;
            while ((command = in.readLine()) != null) {
                // общий счётчик для всех клиентов
                if (command.equals("inc")) out.println(counter.incrementAndGet());
                else out.println("неизвестная команда");
            }
        } catch (IOException e) {
            System.out.println("клиент отключился");
        }
    }
}
