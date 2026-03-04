import java.util.HashSet;

public class Task5 {
    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<Integer>();
        set.add(1);
        set.add(2);
        set.add(3);

        for(Integer num : set) {
            System.out.println(num);
        }
    }
}