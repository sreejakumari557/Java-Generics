package Generic;
import java.util.*;
public class Practice_Arraylist {
	public static void main(String[] args) {

        ArrayList<String> a = new ArrayList<>();

        a.add("Ravi");
        a.add("Kiran");
        a.add("Rahul");
        a.add("Suresh");

        a.add(2, "Arun");

        System.out.println("Student Names:");

        a.forEach(b -> System.out.println(b));

        System.out.println("Total Students: " + a.size());
    }

}
