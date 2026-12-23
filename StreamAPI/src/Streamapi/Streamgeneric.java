package Streamapi;
import java.util.stream.*;
public class Streamgeneric {
	public static void main(String[] args) {
	Stream.generate(()->"java")
	.limit(5)
	.forEach(System.out::println);

	}
}
