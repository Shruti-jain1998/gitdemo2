package Test;

public class Singleton {

	private static Singleton singleInstance;

	private Singleton() {
		System.out.println("Singleton instance created");
	}

	public static Singleton getInstance() {
		if (singleInstance == null) {
			// object not created yet
			singleInstance = new Singleton(); // create it

		}
		return singleInstance; // always return same object
	}

	public static void main(String[] args) {
		// try to get instance multiple times
		Singleton obj1 = Singleton.getInstance();
		Singleton obj2 = Singleton.getInstance();
		Singleton obj3 = Singleton.getInstance();

		// check if all objects are same.
		System.out.println(obj1 == obj2);
		System.out.println(obj2 == obj3);

	}

}
