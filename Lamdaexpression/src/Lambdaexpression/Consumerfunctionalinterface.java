package Lambdaexpression;
import java.util.function.Consumer;

public class Consumerfunctionalinterface {
	public static void main(String[] args) {
		//Consumer<String> s=name -> System.out.println("Student" + name);
		//s.accept("Sreeja");
		Consumer<String> s=name -> System.out.println("Student" + name);
		Consumer<Integer> m=marks -> System.out.println("Marks" + marks);
		s.accept("sreeja");
		m.accept(79);
	}

}
