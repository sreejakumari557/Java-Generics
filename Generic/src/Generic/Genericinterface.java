package Generic;
interface Data<T>{
void display(T value); 
}
class MyData<T> implements Data<T>{
	public void display(T value) {
		System.out.println(value);
	}
}
public class Genericinterface {
	public static void main(String[] args) {
		MyData<Integer> ob=new MyData<>();
		ob.display(100);
		MyData<String> ob2=new MyData<>();
		ob2.display("sreeja");
	}

}
