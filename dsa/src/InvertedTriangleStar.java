public class InvertedTriangleStar {
    public static void main(String[] args) {
        int n=9;
        for(int row=n;row>=0;row--){
            //space
            for(int space=0;space<=n-row;space++){
                System.out.print(" ");
            }
            //star
            for(int star=0;star<=row;star++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
