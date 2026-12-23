package Lambdaexpression;
interface Display{
	void show();	
}
public class Functionalinterface {
	public static void main(String[] args) {
		Display d=new Display() {
		public void show() {
			System.out.println("i am sanjana");
		}
	};
	d .show();
	}

}
