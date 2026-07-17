//An Ip is given identfy the n/w address. Divide the network into two subnetwork.
//Each Subentwork address
//No of host in each subnetwork
//Starting and Ending Ip Address in each nw
//No of usable address in each subnetwork

public class P3 {

    public static void main(String[] args) {

        String network = "200.10.20.0";

        int originalPrefix = 24;
        int newPrefix = originalPrefix + 1;

        int blockSize = 128;          // 256 - 128
        int totalAddress = 128;       // 2^(32-25)
        int usableHost = totalAddress - 2;

        String[] part = network.split("\\.");

        int a = Integer.parseInt(part[0]);
        int b = Integer.parseInt(part[1]);
        int c = Integer.parseInt(part[2]);
        int d = Integer.parseInt(part[3]);

        System.out.println("Original Network");
        System.out.println("----------------");
        System.out.println("Network Address : " + network);
        System.out.println("Default Mask    : 255.255.255.0");
        System.out.println("New Prefix      : /" + newPrefix);
        System.out.println("Subnet Mask     : 255.255.255.128");

        int subnet1Start = d;
        int subnet1End = subnet1Start + blockSize - 1;

        int subnet2Start = subnet1End + 1;
        int subnet2End = subnet2Start + blockSize - 1;

        System.out.println("\nSubnet-1");
        System.out.println("Network Address : " + a + "." + b + "." + c + "." + subnet1Start);
        System.out.println("First Host      : " + a + "." + b + "." + c + "." + (subnet1Start + 1));
        System.out.println("Last Host       : " + a + "." + b + "." + c + "." + (subnet1End - 1));
        System.out.println("Broadcast       : " + a + "." + b + "." + c + "." + subnet1End);
        System.out.println("Usable Hosts    : " + usableHost);

        System.out.println("\nSubnet-2");
        System.out.println("Network Address : " + a + "." + b + "." + c + "." + subnet2Start);
        System.out.println("First Host      : " + a + "." + b + "." + c + "." + (subnet2Start + 1));
        System.out.println("Last Host       : " + a + "." + b + "." + c + "." + (subnet2End - 1));
        System.out.println("Broadcast       : " + a + "." + b + "." + c + "." + subnet2End);
        System.out.println("Usable Hosts    : " + usableHost);
    }
}