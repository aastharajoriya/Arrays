import java.util.Scanner;

public class GCDMultiples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of t ");
        int T = sc.nextInt();
        for (int t = 1; t <= T; t++) {
            System.out.println("Enter the value of a ");
            int a = sc.nextInt();
            System.out.println("Enter the value of b ");
            int b = sc.nextInt();
            System.out.println(a + " " + b + " ");
            int gcd = 1;
            //loop
            for (int i= 1; i <= a && i <= b; i=i+1) {
                if (a % i == 0 && b % i == 0) {
                    gcd = i;

                }

            }
            System.out.println("GCD is : " + gcd);
        }
    }
}