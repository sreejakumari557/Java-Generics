package Streamapi;
import java.io.*;
public class checkexception {
	public static void main(String[] args) {
	try {
		FileReader file=new FileReader("Student.txt");
		System.out.println("file open by sreeja");
		file.close();
	}
	catch(IOException e) {
		System.out.println(e.getMessage());
	}
}
}
