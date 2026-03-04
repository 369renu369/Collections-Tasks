import java.util.*;

public class Task6 {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Java");
        list.add("Java");
        list.add("Python");

        HashSet<String> set = new HashSet<String>(list);

        System.out.println("ArrayList (Allows Duplicates): " + list);
        System.out.println("HashSet (No Duplicates): " + set);
    }
}