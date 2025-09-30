public class Pattern7 {
    public static void main(String[] args) {
        int n = 5;
        for (int row = 0; row < n; row++) {
            for (int space = 0; space <row - 1; space++) {
                System.out.print(" "); // spaces
            }
            for (int col = 0; col <n- row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int row = 0; row < n; row++) {
            for (int space = 0; space < n - row - 1; space++) {
                System.out.print(" "); // spaces
            }
            for (int col = 0; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}