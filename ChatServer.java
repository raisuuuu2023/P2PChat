package p2p;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import javax.swing.JTextArea;

public class ChatServer extends Thread {
    private int port;
    private JTextArea chatArea;

    public ChatServer(int port, JTextArea chatArea) {
        this.port = port;
        this.chatArea = chatArea;
    }

    @Override
    public void run() {
        try (ServerSocket server = new ServerSocket(port)) {
            chatArea.append("Server running on port " + port + "\n");

            while (true) {
                Socket socket = server.accept();

                BufferedReader in =
                        new BufferedReader(new InputStreamReader(socket.getInputStream()));

                String msg = in.readLine();
                chatArea.append("Peer: " + msg + "\n");

                socket.close();
            }
        } catch (Exception e) {
            chatArea.append("Server error: " + e.getMessage() + "\n");
        }
    }
}
