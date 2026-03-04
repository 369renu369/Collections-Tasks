import java.util.ArrayList;
import java.util.Arrays;

public class Task2 {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(10, 20, 30));
        list.remove(Integer.valueOf(20));

        System.out.println("After Removal: " + list);
    }
}