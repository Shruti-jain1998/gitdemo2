package Test;

import java.util.Scanner;

public class asd {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;
		swap(10, 20);
		System.out.println(a + " " + b);

	}

	static void swap(int a, int b) {
		int temp;
		temp = a;
		a = b;
		b = temp;
	}

}
