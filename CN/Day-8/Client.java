import java.net.*;

public class Client {

    public static void main(String[] args) {

        try (MulticastSocket socket = new MulticastSocket(5000)) {

            InetAddress group = InetAddress.getByName("230.0.0.1");

            NetworkInterface networkInterface =
                    NetworkInterface.getByInetAddress(InetAddress.getLocalHost());

            socket.joinGroup(
                    new InetSocketAddress(group, 5000),
                    networkInterface
            );

            System.out.println("Waiting for message...");

            byte[] buffer = new byte[1024];

            DatagramPacket packet =
                    new DatagramPacket(buffer, buffer.length);

            socket.receive(packet);

            String msg = new String(packet.getData(), 0, packet.getLength());

            System.out.println("Received: " + msg);

            socket.leaveGroup(
                    new InetSocketAddress(group, 5000),
                    networkInterface
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}