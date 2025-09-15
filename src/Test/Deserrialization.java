package Test;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Deserrialization {
 public static void main(String[] args) {
	try {
		//reading object from file.
		FileInputStream fis=new FileInputStream("student.ser");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Student s=(Student) ois.readObject();
		ois.close();
		fis.close();
		System.out.println("Object Deserialized");
		System.out.println("ID: "+s.age+" "+"name"+s.name);
		
	}catch(Exception e) {
		e.printStackTrace();
	}
}
}
