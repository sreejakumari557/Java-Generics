package Generic;
class Person <T,U>{
	private T value;
	private U name;
	public void setValue(T value,U name) {
		this.value=value;
		this.name=name;
	}
	public T getValue() {
		return value;
	}
	public U getName() {
		return name;
	}
}
public class genericDemo1 {
	public static void main(String[] args) {
		Person<Integer,String> b1=new Person<>();
		b1.setValue(100,"sreeja");
		System.out.println(b1.getValue() + " " + b1.getName());
		Person<String,Integer>b2=new Person<>();
		b2.setValue("Sreeja",4000);
		System.out.println(b2.getValue() + " "+ b2.getName());
	}
}

