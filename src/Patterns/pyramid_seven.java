package Patterns;

public class pyramid_seven {

	public static void main(String[] args) {
		int a=2;
		int n=4;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*");
				
			}
			System.out.println();
		}

	}

}
