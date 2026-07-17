//PS: Gven the address 23.56.7.91 and Default Match for Class A.Find the n/w Address
public class P1 {
    static void printIp(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]);
            if(i<3)
            {
                System.out.print('.');
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        String ip="23.56.7.91";
        String[] ipStrArr=ip.split("\\.");
        int[] ipArr=new int[ipStrArr.length];
        int i=0;
        for(String s:ipStrArr)
        {
            ipArr[i]=Integer.parseInt(s);
            i++;
        }
        int[] defaultNw={255,0,0,0};
        System.out.println("IP Address: ");
        printIp(ipArr);
        System.out.println("Default Mask: ");
        printIp(defaultNw);
        System.out.println("Network Address: ");
        int[] nwAdd=new int[4];
        for(int p=0;p<ipArr.length;p++)
        {
            nwAdd[p]=ipArr[p]&defaultNw[p];
        }
        printIp(nwAdd);
    }
}