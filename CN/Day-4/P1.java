//WAP to identify the class of a given IP address.

import java.util.Scanner;

public class P1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE IP ADD: ");
        String ip=sc.next();
        String[] ipArr=ip.split("\\.");
        int startingIdx=Integer.parseInt(ipArr[0]);
        if(startingIdx>=0 && startingIdx<=127)
        {
            System.out.println("Class A");
        }
        else if(startingIdx>=128 && startingIdx<=191)
        {
            System.out.println("Class B");
        }
        else if(startingIdx>=192 && startingIdx<=223)
        {
            System.out.println("Class C");
        }
        else if(startingIdx>=224 && startingIdx<=239)
        {
            System.out.println("Class D");
        }
        else if(startingIdx>=240 && startingIdx<=255)
        {
            System.out.println("Class E");
        }
        else
        {
            System.out.println("Invalid Ip");
        }
        sc.close();
    }
}