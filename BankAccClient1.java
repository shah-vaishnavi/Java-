package oop.bank;

public class BankAccClient1 {
	
	public static void main(String[] args) {
		BankAccount ac1 = new SavingAccount("Madan", 1000);
		ac1.displyAccontDetails();
		ac1.withdraw(1030);
		ac1.displyAccontDetails();
		
		System.out.println();
		//BankAccount.accSeed = 3;
		
		ac1 = new CurrenetAccount("Monika",1000);
		ac1.displyAccontDetails();
		ac1.withdraw(6000);
		ac1.displyAccontDetails();
	}
}
