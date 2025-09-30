import java.util.ArrayList;

public class ArrayList2D {
    public static void main(String[] args) {
        ArrayList<Integer>a=new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        ArrayList<Integer>b=new ArrayList<>();
        b.add(40);
        b.add(50);
        b.add(60);
        b.add(70);
        ArrayList<Integer>c=new ArrayList<>();
        c.add(80);
        c.add(90);
        c.add(100);
        ArrayList<ArrayList<Integer>>arr=new ArrayList<>();
        arr.add(a);arr.add(b);arr.add(c);
//        for(int i=0;i<arr.size();i++){
//            for (int j=0;j<arr.get(i).size();j++){
//                System.out.print(arr.get(i).get(j)+" ");
//            }
        for(ArrayList<Integer>list:arr){
            for(int ele:list){
            System.out.print (ele+" ");
        }
            System.out.println();
        }
    }
}
m