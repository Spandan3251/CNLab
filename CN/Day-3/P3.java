//A supernet has a first Address of 205.16.32.0 and a supernet mask of 255.255.248.0 How many blocks are there
//in this supernet and what is the range of adress.
public class P3 {
    public static void main(String[] args) {
        String firstAddress="205.16.32.0";
        String mask="255.255.248.0";
        int prefix=21;

        int totalAddress=(int)Math.pow(2, 32-prefix);
        int blocks=totalAddress/256;
        int blocksize=256-248;
        String startIp=firstAddress;
        String endIp="205.16.39.255";

        //Default mask
        System.out.println("Supernet Mask: "+mask);
        System.out.println("CIDR notation: "+prefix);
        System.out.println("Total Address: "+totalAddress);
        System.out.println("NO Of blocks: "+blocks);
        System.out.println("Block size: "+blocksize);
        System.out.println("Address range: ");
        System.out.println(startIp+","+endIp);
    }
}