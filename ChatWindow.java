package p2p;

import javax.swing.*;
import java.awt.*;

public class ChatWindow {

    public static void main(String[] args) {

        // Ask user for settings
        String myPortStr = JOptionPane.showInputDialog("Enter YOUR port:");
        int myPort = Integer.parseInt(myPortStr);

        String peerIP = JOptionPane.showInputDialog("Enter peer IP:");
        String peerPortStr = JOptionPane.showInputDialog("Enter peer port:");
        int peerPort = Integer.parseInt(peerPortStr);

        // Window setup
        JFrame frame = new JFrame("P2P Chat App");
        frame.setSize(450, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(chatArea);

        JTextField messageField = new JTextField();

        frame.setLayout(new BorderLayout());
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(messageField, BorderLayout.SOUTH);

        frame.setVisible(true);

        // Start server thread
        ChatServer server = new ChatServer(myPort, chatArea);
        server.start();

        // Send message on ENTER
        messageField.addActionListener(e -> {
            String msg = messageField.getText();

            ChatClient.sendMessage(peerIP, peerPort, msg);
            chatArea.append("You: " + msg + "\n");

            messageField.setText("");
        });
    }
}
