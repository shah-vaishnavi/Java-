package oop;

public class BankAccClient3 {
	
	public static void main(String[] args) {
		int acnums[] = {111,113,115,117};
		String names[] = {"Ankita", "Beena", "Chirag"}; 
		double amount[] = {1000,750, 1260};
		BankAccount accounts[] = new BankAccount[3];
		//create and store objects in an array
		for(int i=0; i<accounts.length;i++) {
			accounts[i] = new BankAccount(acnums[i], names[i]) ;
			//double amt = 10000 * Math.random();
			accounts[i].deposite(amount[i]);
		}
		
		for(int i=0; i<accounts.length;i++) {
			accounts[i].displyAccontDetails();
			System.out.println();
		}
		 

	}

}
