import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5300);
        System.out.println("Server is Waiting...");

        Socket s = ss.accept();
        System.out.println("Connection Done");

        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter pw = new PrintWriter(s.getOutputStream(), true);

        String msg = br.readLine();
        System.out.println("Received from client: " + msg);

        pw.println(msg);

        s.close();
        ss.close();
    }
}