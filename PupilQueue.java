import java.util.LinkedList;
import java.util.Queue;

public class PupilQueue {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.add("A");
        queue.add("B");
        queue.add("C");
        queue.add("D");
        queue.add("E");
        queue.add("F");
        queue.add("G");

        System.out.println("Queue: " + queue);
        queue.remove();
        queue.remove();

        System.out.println("After removing two pupils: " + queue);
    }
}
