public class Colwise2DArr {
    public static void main(String[] args) {
        int[][]arr={
                {6,0,2,7,6},
                {1,3,7,20,2},
                {9,94,5,2,26}
        };
        for(int i=0;i<arr[0].length;i++){
            for(int j=0;j< arr.length;j++){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
    }
}
