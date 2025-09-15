package Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class name {

	public static void main(String[] args) {

//		String a=new String("Shruti");
//		String b=new String("Shruti");
//		System.out.println(a.charAt(0));
//		
//		System.out.println(a==b);
//		System.out.println("kunal");
//		System.out.println(56);
//		System.out.println(new int[] {1,2,3});   //method overloading , same method println diff parameters.
//		
		
		String name=null;
		System.out.println(name);
		System.out.println(56);  //Interger.toString
		//it is calling to string method, anything u print in println, it calls toString method
		System.out.println("Kunal");  //return (obj == null) ? "null" : obj.toString(); if null print null othersiw to string
		System.out.println(new int[] {1,2,3});  //will call .value then.toString 
		
		//obj can be of many types, java dont know what to print?
		//so it printed default tostring()  with format-> 
		//return getClass().getName() + "@"+Integer.toHexString(hashCode());
		//we can override this method, i dont want java to use this method toString , i want to 
		//use my own toString method thats why we do like Arrays.toString 
		//.this is called function overriding.
		
		
		//we can also create our own toString method as well
		Integer num=new Integer(50);
		System.out.println(num.toString());
		
		
		
		
	}

}
