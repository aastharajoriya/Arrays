public class rwWithMaxSum {
    public static void main(String[] args) {
        int[][] arr = {
                {6, 0, 2, 7, 6},
                {1, 3, 7, 2, 2},
                {9, 9, 4, 5, 2}
        };

        int maxSum = Integer.MIN_VALUE;
        int rowIndex = -1;

        for (int row = 0; row < arr.length; row++) {
            int sum = 0;
            for (int col = 0; col < arr[row].length; col++) {
                sum += arr[row][col];
            }
            if (sum > maxSum) {
                maxSum = sum;
                rowIndex = row;
            }
        }

        System.out.println("Row with maximum sum: " + rowIndex);
        System.out.println("Maximum sum: " + maxSum);
    }
}
