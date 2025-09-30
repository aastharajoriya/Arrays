public class TriangleStar {
    public static void main(String[] args) {
        int n=8;
        for(int row=0;row<=n;row++){
            //space
            for(int space=1;space<=n-row;space++){
                System.out.print(" ");
            }
            //print starts
            for (int star=0;star<=row;star++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
