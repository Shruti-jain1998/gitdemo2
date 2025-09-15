package Test;

public class CustomExceptionDemo {

	public static void main(String[] args) {
		BankAccount account = new BankAccount();
		try {
			account.withdraw(500); // will throw exception
		} catch (InsufficientBalanceException e) {
			System.out.println("Caught Exception: " + e.getMessage());
		}

	}

}
