package Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Student implements Comparable<Student> {

	int age;
	String name;

	@Override
	public String toString() {
		return "Student [age=" + age + ", name=" + name + "]";
	}

	public Student(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}

	@Override
	public int compareTo(Student that) {
		if (this.age > that.age)
			return 1;
		else
			return -1;

	}

	public static void main(String[] args) {
		List<Student> list = new ArrayList<Student>();
		list.add(new Student(12, "shruti"));
		list.add(new Student(23, "tini"));
		Collections.sort(list); // uses compareTo()
		for (Student s : list) {
			System.out.println(s);
		}
	}

}
