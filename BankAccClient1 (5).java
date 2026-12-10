package oop;

public class BankAccClient1 {
	
	public static void main(String[] args) {
		BankAccount ac1 = new BankAccount(101, "Madan", 1000);
		ac1.displyAccontDetails();
		System.out.println();
		
		BankAccount ac2 = new BankAccount(201, "Monika");
		ac2.displyAccontDetails();
		

	}

}
