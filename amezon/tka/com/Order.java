package amezon.tka.com;

public class Order {
	
	int orderId;
	
	public Order(int orderId) {
		
		this.orderId = orderId;
		
		
	}
	public void placeOrder() {
		
		System.out.println("Order Placed Successfully");
	}

}
