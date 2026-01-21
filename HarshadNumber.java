import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num;
        int sum = 0;

        // Calculate sum of digits
        while (temp > 0) {
            sum += temp % 10;     18 mod 10= 8, sum=8
            temp /= 10;      218/10=1-> temp=1
        }

        // Check Harshad condition
        if (num % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not Harshad Number");
        }
    }
}
