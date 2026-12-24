import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 5000);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner sc = new Scanner(System.in)) {
            System.out.println("enter — прибавить 1, exit — выход");
            while (!sc.nextLine().equals("exit")) {
                out.println("inc");
                System.out.println("счётчик: " + in.readLine());
            }
        }
    }
}
