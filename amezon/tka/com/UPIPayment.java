package amezon.tka.com;

public class UPIPayment implements Payment {
	
	@Override
	
	public void pay(double amount) {
		
		System.out.println("Paid using UPi : "+amount);
		
	}

}
