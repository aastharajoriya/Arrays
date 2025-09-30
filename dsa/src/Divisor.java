import java.util.Scanner;

public class Divisor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number ");
        int n=sc.nextInt();
        int count=0;
        //divisor- 1,3,5,15
        System.out.println("Divisor are : ");
        for(int i=1;i<=n;i++) {
            if (n % i == 0) {
                count=count+1;
                System.out.print(i+" ");

            }


        }
        System.out.println();
        System.out.println(count + "==> divisor total ");
        if(count==2){
            System.out.println("prime number");
        }else {
            System.out.println("Not prime Number");
        }

    }
}
