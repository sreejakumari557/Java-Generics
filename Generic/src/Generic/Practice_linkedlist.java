package Generic;
import java.util.*;
public class Practice_linkedlist {
	public static void main(String[] ags) {
	LinkedList<Integer> a = new LinkedList<>();
    a.add(10);
    a.add(20);
    a.add(30);
    a.add(40);
    a.add(50);
    a.addFirst(5);
    a.addLast(60);
    a.removeFirst();
    a.removeLast();
    System.out.println("LinkedList Elements:");
    a.forEach(b -> System.out.println(b));
    System.out.println("Total Elements: " + a.size());
}

}
