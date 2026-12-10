package oop;

public class BankAccClient4 {
	
	public static void main(String[] args) {
		int acnums[] = {111,113,115,117};
		String names[] = {"Ankita", "Beena", "Chirag"}; 
		double amount[] = {1000,750, 1260};
		SavingAccount ac1 = new SavingAccount(501, "Meena", 3000);
		ac1.displyAccontDetails();
		System.out.println();
		ac1.deposite(100);
		ac1.displyAccontDetails();
	}

}
