package FoodDeliverySystem;

public abstract class FoodOrder {

	int orderId;
	String customerName;
	double orderAmount;

	abstract double deliveryCharges();

	abstract String displayOrderDetails();

	public FoodOrder() {

	}

	public FoodOrder(int orderId, String customerName, double orderAmount) {
		super();
		this.orderId = orderId;
		this.customerName = customerName;
		this.orderAmount = orderAmount;
	}

	@Override
	public String toString() {
		return "FoodOrder [orderId=" + orderId + ", customerName=" + customerName + ", orderAmount=" + orderAmount
				+ "]";
	}

}
