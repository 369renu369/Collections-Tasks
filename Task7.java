import java.util.*;

public class Task7 {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<String, Integer>();
        map.put("Ravi", 85);
        map.put("Kumar", 90);

        ArrayList<String> names = new ArrayList<String>(map.keySet());

        System.out.println("Names List: " + names);
        System.out.println("Marks Map: " + map);
    }
}