package Streamapi;
import java.util.*;
public class Mapmethod {
	public static void main(String[] args) {
		List<String> names=Arrays.asList("java","python","spring");
		names.stream()
		.map(String::toUpperCase)
		.forEach(System.out::println);
	}

}
