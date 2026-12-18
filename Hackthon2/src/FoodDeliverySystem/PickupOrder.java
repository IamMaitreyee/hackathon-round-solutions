package FoodDeliverySystem;

public class PickupOrder extends FoodOrder implements Payment, OrderTracking {

	public PickupOrder() {
	}

	public PickupOrder(int orderId, String customerName, double orderAmount) {
		super(orderId, customerName, orderAmount);
	}

	@Override
	public String trackOrderStatus() {
		return "Ready for pickup";
	}

	@Override
	public boolean makePayment() {
		System.out.println("Payment received: " + (orderAmount + deliveryCharges()));
		return true;
	}

	@Override
	double deliveryCharges() {
		return 50.0;
	}

	@Override
	String displayOrderDetails() {
		return  "Home delivery order " + orderId
                + "\n | Customer: " + customerName
                + "\n | Amount: " + orderAmount
                + "\n | Delivery charge: " + deliveryCharges()
                + "\n | Total: " + (orderAmount + deliveryCharges());
	}

}
