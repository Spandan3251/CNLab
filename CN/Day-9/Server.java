import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {

        try {

            ServerSocket ss = new ServerSocket(5000);

            System.out.println("Server is waiting...");

            Socket s = ss.accept();

            System.out.println("Client Connected.");

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));

            PrintWriter pw = new PrintWriter(
                    s.getOutputStream(), true);

            String msg = br.readLine();

            System.out.println("Received : " + msg);

            msg = msg.toUpperCase();

            pw.println(msg);

            s.close();
            ss.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}