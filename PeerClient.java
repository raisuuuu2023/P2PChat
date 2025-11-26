import java.io.PrintWriter;
import java.net.Socket;

public class PeerClient {

    public static void sendMessage(String host, int port, String message) {
        try {
            Socket socket = new Socket(host, port);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println(message);
            socket.close();
        } catch (Exception e) {
            System.out.println("Send error: " + e.getMessage());
        }
    }
}
