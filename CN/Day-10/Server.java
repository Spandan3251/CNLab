import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server Waiting...");

        Socket s = ss.accept();

        BufferedReader br = new BufferedReader(
                new InputStreamReader(s.getInputStream()));

        PrintWriter pw = new PrintWriter(
                s.getOutputStream(), true);

        String frame;

        while (!(frame = br.readLine()).equals("END")) {

            System.out.println("Received Frame : " + frame);

            pw.println("ACK " + frame);

        }

        s.close();
        ss.close();
    }
}