//WAP to Find the IP address of the local machine or any other machine
import java.net.*;
public class P1 {
    public static void main(String[] args)throws Exception {
        try {
            InetAddress localAdd=InetAddress.getLocalHost();
            System.out.println("Local Host IP: ");
            System.out.println("HOST: "+localAdd.getHostName());
            System.out.println("Ip Address: "+localAdd.getHostAddress());

            InetAddress address=InetAddress.getByName("www.youtube.com");
            System.out.println("HOST: "+address.getHostName());
            System.out.println("Ip Address: "+address.getHostAddress());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}