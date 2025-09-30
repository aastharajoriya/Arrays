public class Pattern5 {
    public static void main(String[] args) {
        int n=4;
        for(int row=0;row<=2*n;row++){
            int totalcolsInRow=row>n?2*n-row:row;
            for(int c=0;c<=totalcolsInRow;c++){
       System.out.print("*");
            }
            System.out.println();
        }
    }
}
