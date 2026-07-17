import java.util.Scanner;

public class CRC {

    static String xor(String a, String b) {
        StringBuilder result = new StringBuilder();

        for (int i = 1; i < b.length(); i++) {
            if (a.charAt(i) == b.charAt(i))
                result.append('0');
            else
                result.append('1');
        }

        return result.toString();
    }

    static String mod2div(String dividend, String divisor) {

        int pick = divisor.length();

        String temp = dividend.substring(0, pick);

        while (pick < dividend.length()) {

            if (temp.charAt(0) == '1')
                temp = xor(divisor, temp) + dividend.charAt(pick);
            else
                temp = xor("0".repeat(divisor.length()), temp) + dividend.charAt(pick);

            pick++;
        }

        if (temp.charAt(0) == '1')
            temp = xor(divisor, temp);
        else
            temp = xor("0".repeat(divisor.length()), temp);

        return temp;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Data Bits: ");
        String data = sc.next();

        System.out.print("Enter Generator Polynomial: ");
        String divisor = sc.next();

        String appendedData = data + "0".repeat(divisor.length() - 1);

        String remainder = mod2div(appendedData, divisor);

        String codeword = data + remainder;

        System.out.println("\nSender Side");
        System.out.println("Appended Data : " + appendedData);
        System.out.println("CRC Remainder : " + remainder);
        System.out.println("Codeword Sent : " + codeword);

        System.out.print("\nEnter Received Codeword: ");
        String received = sc.next();

        String check = mod2div(received, divisor);

        boolean error = false;

        for (int i = 0; i < check.length(); i++) {
            if (check.charAt(i) == '1') {
                error = true;
                break;
            }
        }

        if (error)
            System.out.println("Error Detected!");
        else
            System.out.println("No Error Detected.");

        sc.close();
    }
}