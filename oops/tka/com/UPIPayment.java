package oops.tka.com;

public class UPIPayment implements Payment{
	
	public void pay(double amount) {
		
		System.out.println("Paid through UPI :"+amount);
	}

}
