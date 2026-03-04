import java.util.*;

public class Task10 {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<Integer, String>();
        map.put(1, "Java");
        map.put(2, "SQL");

        LinkedList<String> list = new LinkedList<String>(map.values());

        System.out.println("HashMap: " + map);
        System.out.println("LinkedList Values: " + list);
    }
}