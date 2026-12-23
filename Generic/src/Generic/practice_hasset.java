package Generic;
import java.util.*;

public class practice_hasset {
	public static void main(String[] args) {

        HashSet<Integer> a = new HashSet<>();

        a.add(101);
        a.add(102);
        a.add(103);
        a.add(104);
        a.add(105);

        a.add(103);
        a.add(106);

        a.remove(102);

        System.out.println("HashSet Elements:");

        a.forEach(b -> System.out.println(b));

        System.out.println("Does 104 exist? " + a.contains(104));

        System.out.println("Total Elements: " + a.size());
    }

}
