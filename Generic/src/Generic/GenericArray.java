package Generic;

public class GenericArray {
	public static <T> void printArray(T[] arr) {
		for(T value:arr) {
			System.out.println(value);
		}
	}
	public static void main(String[] args) {
		Integer[] number = {10,20,30};
		printArray(number);
		String[] name = {"a","b","c"};
		printArray(name);
		
	}

}
