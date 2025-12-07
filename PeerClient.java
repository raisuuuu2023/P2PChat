import java.io.PrintWriter;
import java.net.Socket;

public class PeerClient {

    public static void sendMessage(String host, int port, String msg) {
        try {
            Socket socket = new Socket(host, port);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println(msg);
            socket.close();
        } catch (Exception e) {
            System.out.println("Send Error: " + e.getMessage());
        }
    }
}
