package amezon.tka.com;

public class Main {
	
	public static void main(String[] args) {
		
		Customer customer = new Customer(101,"Ankita");
		
		customer.displayUser();
		
		customer.shop();
		
		Product p1 = new Product(1,"Laptop",65000);
		Product p2 = new Product(2,"mouse", 800);
		Product p3 = new Product (3, "keybord", 1200);
		
		Card cart = new Card();
		cart.addProduct(p1);
		cart.addProduct(p2);
		cart.addProduct(p3);
		
		cart.showCard();
		
		Payment payment;
		
		payment = new UPIPayment();
		
		payment.pay(67000);
		
		Order order = new Order(1001);
		
		order.placeOrder();
		
		Delivery d = new Delivery();
		
		d.deliver();
		
		Admin admin = new Admin(1,"Rahul");
		
		admin.addProduct();
		
		
		
		
	}

}
