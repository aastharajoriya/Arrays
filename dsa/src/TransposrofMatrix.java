public class TransposrofMatrix {
    public static void main(String[] args) {
        int[][] arr = {{2, 8, 5, 3}, {8, 2, 5, 1}, {6, 1, 9, 5}};

        // Print original matrix
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        // In-place transpose (⚠ works only for square matrices!)
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0 + 1; j < i; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            

            System.out.println("=========================================================");
            // Print transposed matrix
            System.out.println(arr[i][j] + " ");
        }
    }
    // Helper print method

    }
}
