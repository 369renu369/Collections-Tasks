import java.util.*;

public class Task9 {
    public static void main(String[] args) {

        PriorityQueue<Integer> queue = new PriorityQueue<Integer>();
        queue.add(20);
        queue.add(10);
        queue.add(20);

        HashSet<Integer> set = new HashSet<Integer>(queue);

        System.out.println("Queue: " + queue);
        System.out.println("Unique Elements in Set: " + set);
    }
}