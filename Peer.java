import java.util.Scanner;

public class Peer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter YOUR port: ");
        int myPort = Integer.parseInt(sc.nextLine());

        System.out.print("Enter target IP (ex: 127.0.0.1): ");
        String peerIP = sc.nextLine();

        System.out.print("Enter target port: ");
        int peerPort = Integer.parseInt(sc.nextLine());

        new PeerServer(myPort).start();

        while (true) {
            System.out.print("You: ");
            String msg = sc.nextLine();
            PeerClient.sendMessage(peerIP, peerPort, msg);
        }
    }
}
