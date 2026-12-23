package Lambdaexpression;

public class Lambdaexpression {
	public static void main(String[] args) {
		Runnable r=()->{
			System.out.println("hello java 8");
		};
		//Thread t=new Thread();
		//t.start();
		r.run();
	} 
}
