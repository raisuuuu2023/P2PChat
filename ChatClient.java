package p2p;

import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {

    public static void sendMessage(String host, int port, String msg) {
        try (Socket socket = new Socket(host, port)) {
            PrintWriter out =
                    new PrintWriter(socket.getOutputStream(), true);

            out.println(msg);
        } catch (Exception e) {
            System.out.println("Send error: " + e.getMessage());
        }
    }
}
