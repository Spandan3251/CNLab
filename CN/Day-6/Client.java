import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.*;
public class Client {
    public static void main(String[] args)throws Exception{
        try {

            Socket socket = new Socket("localhost", 5300);

            System.out.println("Connected to Server");
            BufferedReader br=new BufferedReader(new InputStreamReader(socket.getInputStream()));
            System.out.println("Date & Time: ");
            System.out.println(br.readLine());
            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}