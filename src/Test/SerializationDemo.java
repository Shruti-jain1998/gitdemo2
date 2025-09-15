package Test;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerializationDemo {

	public static void main(String[] args) {
		try {
			Student s = new Student(101, "Shruti");
			// writing object to file.
			FileOutputStream fos = new FileOutputStream("student.ser");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(s);
			oos.close();
			fos.close();
			System.out.println("Object Serialized");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
