package Lambdaexpression; 
interface Calculator{
	int add(int a,int b);
}

public class LambdaWithmultipleparametres {
	public static void main(String[] args) {
		//Calculator c=(a,b)->{
		//	return a+b;
		//};
		Calculator c=(a,b)-> a*b;
		System.out.println(c.add(100,100));
	}

}
