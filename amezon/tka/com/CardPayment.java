package amezon.tka.com;

public class CardPayment implements Payment {
	
	@Override
	
	public void pay(double amount) {
		
		System.out.println("Paid using Debit Card : "+amount);
	}

}
