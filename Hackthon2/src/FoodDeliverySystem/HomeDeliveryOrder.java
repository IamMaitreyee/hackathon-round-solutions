package FoodDeliverySystem;

public class HomeDeliveryOrder extends FoodOrder implements Payment, OrderTracking {

	public HomeDeliveryOrder() {

	}

	public HomeDeliveryOrder(int orderId, String customerName, double orderAmount) {
		super(orderId, customerName, orderAmount);
	}

	@Override
	double deliveryCharges() {
		return 50.0;
	}

	@Override
	String displayOrderDetails() {
		return "Home delivery order " + orderId + "\n | Customer: " + customerName + "\n | Amount: " + orderAmount
				+ "\n | Delivery charge: " + deliveryCharges() + "\n | Total: " + (orderAmount + deliveryCharges());
	}

	@Override
	public String trackOrderStatus() {

		return "Out for delivery";
	}

	@Override
	public boolean makePayment() {
		System.out.println("Payment received: " + (orderAmount + deliveryCharges()));
		return true;
	}

}
