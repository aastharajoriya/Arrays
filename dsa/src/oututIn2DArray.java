public class oututIn2DArray {
    public static void main(String[] args) {
        int[][]arr={{6,0,2,7,6},{1,3,7,2,2},{9,9,4,5,2}};
//        System.out.println(arr.length+" "+arr[0].length);//row length
        int sum=0;
        for(int row=0;row< arr.length;row++){
            for(int col=0;col<arr[0].length;col++){
                System.out.print(arr[row][col]+" ");
                sum+=arr[row][col];

            }

            System.out.println();
        }
        System.out.println(sum+"==>sum");
    }
}
