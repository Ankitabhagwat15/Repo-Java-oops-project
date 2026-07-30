package oops.tka.com;

public class Main {
	
	public static void main(String[] args) {
		
		SavingAccount s = new SavingAccount("ANkita",50000);
		
		s.deposit(10000);
		
		s.show();
		
		Payment p = new UPIPayment();
		
		p.pay(5000);
	}

}
