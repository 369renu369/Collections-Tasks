import java.util.*;

public class Task8 {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(50);
        list.add(10);
        list.add(30);

        Collections.sort(list);

        LinkedList<Integer> linkedList = new LinkedList<Integer>(list);

        System.out.println("Sorted ArrayList: " + list);
        System.out.println("LinkedList: " + linkedList);
    }
}