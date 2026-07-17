import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        BufferedReader br = new BufferedReader(
                new InputStreamReader(s.getInputStream()));
        PrintWriter pw = new PrintWriter(
                s.getOutputStream(), true);
        for (int i = 1; i <= 5; i++) {
            System.out.println("Sending Frame " + i);
            pw.println(i);
            System.out.println(br.readLine());
        }
        pw.println("END");
        s.close();

    }
}