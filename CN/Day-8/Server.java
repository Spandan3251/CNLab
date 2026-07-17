import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class Server {

    public static void main(String[] args) {

        try (MulticastSocket socket = new MulticastSocket()) {

            String message = "Hello from Multicast Server!";
            InetAddress group = InetAddress.getByName("230.0.0.1");

            DatagramPacket packet = new DatagramPacket(
                    message.getBytes(),
                    message.length(),
                    group,
                    5000
            );

            socket.send(packet);

            System.out.println("Hello from Multicast Server.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}