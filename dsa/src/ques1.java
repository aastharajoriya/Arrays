public class ques1 {
    public static void main(String[] args) {


        //all the  even number between 1 to n
        int i = 2;
        int n = 15;
        System.out.println("even");
        while(i<=n){

            System.out.print(i+",");
            i=i+2;
        }
        System.out.println();
        System.out.println("odd ");
        for(int a=1;a<=n;a+=2){
            System.out.print(a+",");

        }
        System.out.println();
        System.out.println("1 to N");
        for(i=n;i>=1;i=i-2){

            System.out.print(i+",");
        }

    }
}
