//What is the subnetwork adress if the destination address 200.45.34.56 and the subnet mask is 255.255.240.0

public class P2 {
    static void printIp(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < 3) {
                System.out.print('.');
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String ip = "200.45.34.56";
        String[] ipStrArr = ip.split("\\.");
        int[] ipArr = new int[ipStrArr.length];
        int i = 0;
        for (String s : ipStrArr) {
            ipArr[i] = Integer.parseInt(s);
            i++;
        }
        int[] defaultNw = { 255, 255, 240, 0 };
        System.out.println("Destination IP Address: ");
        printIp(ipArr);
        System.out.println("Default Mask: ");
        printIp(defaultNw);
        System.out.println("Subnetwork Address: ");
        int[] nwAdd = new int[4];
        for (int p = 0; p < ipArr.length; p++) {
            nwAdd[p] = ipArr[p] & defaultNw[p];
        }
        printIp(nwAdd);
    }
}