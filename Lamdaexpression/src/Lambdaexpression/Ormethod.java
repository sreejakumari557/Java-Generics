package Lambdaexpression;
import java.util.*;
import java.util.function.Predicate;

public class Ormethod {
	public static void main(String[] args) {
		Predicate<Integer> p1=n -> n>10;
		Predicate<Integer> p2=n-> n<50;
		System.out.println(p1.and(p2).test(25));
		System.err.println(p1.or(p2).test(5));
		System.out.println(p1.negate().test(25));
	}
} 