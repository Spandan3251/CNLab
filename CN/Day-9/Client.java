import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {

        try {

            Socket s = new Socket("localhost", 5000);

            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in));

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));

            PrintWriter pw = new PrintWriter(
                    s.getOutputStream(), true);

            System.out.print("Enter lowercase message: ");

            String msg = keyboard.readLine();

            pw.println(msg);

            String response = br.readLine();

            System.out.println("Uppercase Message: " + response);

            s.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}