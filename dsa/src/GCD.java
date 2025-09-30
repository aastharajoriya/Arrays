public class GCD {
    public static void main(String[] args) {
        int a=20;
        int b=12;
        int divisor=1;
        for(int i=1;i<=a&&i<=b;i++){
            if(a%i==0&&b%i==0){
                divisor=i;

            }

        }
        System.out.println("GCD is : "+divisor);
    }
}
