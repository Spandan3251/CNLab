import java.io.PrintWriter;
import java.util.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5300);
        System.out.println("Server is waiting...");
        Socket socket = ss.accept();

        InetAddress ipAddress = socket.getInetAddress();
        System.out.println("Client Connected.");
        System.out.println("Client Ip Address: " + ipAddress.getHostAddress());

        PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
        pw.println(new Date());
        socket.close();
        ss.close();
    }
}