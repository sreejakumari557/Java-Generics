package Streamapi;
import java.util.function.Consumer;

public class staticmethodinsideconsumer {
	static void display(String name) {
		System.out.println(name);
	}
	public static void main(String[] args) {
		Consumer<String>c=staticmethodinsideconsumer::display;
		c.accept("java");
	}

}
