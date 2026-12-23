package Lambdaexpression;
import java.util.*;

public class Function {
	public static void main(String[] args) {
		java.util.function.Function<Integer,Integer> s=n -> n*n;
		System.out.println(s.apply(5));
		System.out.println(s.apply(10)); 
		}

}
