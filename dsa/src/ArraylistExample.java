import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

public class ArraylistExample {
    public static void main(String[] args) {
        ArrayList<Integer>arr=new ArrayList<>();
        arr.add(25);
        arr.add(12);
        arr.add(13);
        arr.add(19);
//        for(int i=0;i<arr.size();i++){
//
        Iterator<Integer>i=arr.iterator();
        while (i.hasNext()){
            System.out.print(i.next()+" ");

        }
        System.out.println();
        arr.remove(arr.size()-1);
        System.out.print(arr);
        System.out.println();
        Collections.reverse(arr);
        System.out.println(arr);
    }
}
