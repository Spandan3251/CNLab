//WAP TO Convert an Ip to its Binary

import java.util.Scanner;

public class P2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE IP ADD: ");
        String ip=sc.next();
        String[] ipArr=ip.split("\\.");
        StringBuilder s=new StringBuilder();
        for(int i=0;i<4;i++)
        {
            int x=Integer.parseInt(ipArr[i]);
            s.append(String.format("%8s", Integer.toBinaryString(x)).replaceAll(" ", "0"));
            if(i<3)
            {
                s.append(".");
            }
        }
        System.out.println("Binary Ip: ");
        System.out.println(s);
        sc.close();
    }
}