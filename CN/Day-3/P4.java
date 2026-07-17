//A small Org is given a block with begining address & prefix len 205.16.37.24/29.
// What is the range of address;
public class P4 {
    public static void main(String[] args) {
        String network="205.16.37.24";
        int prefix=29;

        int totalAddress=(int)Math.pow(2, 32-prefix);
        String[] parts=network.split("\\.");
        int lastOctet=Integer.parseInt(parts[3]);//24
        int start=lastOctet;
        int end=start+totalAddress-1;
        for(int i=start;i<=end;i++)
        {
            System.out.println("205.16.37."+i);
        }
        System.out.println("BroadCast Address: "+"205.16.37."+end);
    }
}