package Patterns;

public class half_pyramid {

	public static void main(String[] args) {
		//row number is equal to the total column 
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println(" ");
		}

	}

}
