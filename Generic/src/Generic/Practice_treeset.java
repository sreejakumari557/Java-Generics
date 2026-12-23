package Generic;
import java.util.*;
public class Practice_treeset {
	public static void main(String[] args) {
        TreeSet<Integer> a = new TreeSet<>();
        a.add(50);
        a.add(10);
        a.add(40);
        a.add(20);
        a.add(30);
        a.add(30);
        a.add(60);
        a.remove(20);
        System.out.println("TreeSet Elements:");
        a.forEach(b -> System.out.println(b));
        System.out.println("Does 40 exist? " + a.contains(40));
        System.out.println("First Element: " + a.first());
        System.out.println("Last Element: " + a.last());
        System.out.println("Total Elements: " + a.size());
    }

}
