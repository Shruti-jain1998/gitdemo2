package Patterns;

public class solid_rombus {

	public static void main(String[] args) {
		int n=5;
		for(int i=1;i<=n;i++){
			
				
			//spaces
			int space=n-i;
			for(int j=1;j<=space;j++) {
				System.out.print(" ");
			}
			
			for(int j=1;j<=5;j++) {
				System.out.print("*");
			}
				
				
		System.out.println();
			
		}
	}

}
