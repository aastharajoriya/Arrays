import java.util.Arrays;

public class practiceProb {
        public static void main(String[] args) {
            int[] arr = {10, 20, 30, 40, 50,60};

            for (int i = 0; i < arr.length; i++) {
                if (i % 2 == 0) {          // even index
                    arr[i] = arr[i] + 10;
                } else {                   // odd index
                    arr[i] = arr[i] * 2;
                }
            }

            System.out.println(Arrays.toString(arr));
        }
    }


