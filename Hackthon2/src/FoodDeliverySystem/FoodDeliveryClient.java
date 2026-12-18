package FoodDeliverySystem;

public class FoodDeliveryClient {
    public static void main(String[] args) {
        HomeDeliveryOrder homeOrder =
                new HomeDeliveryOrder(101, "Asha", 450.00);

        System.out.println(homeOrder.displayOrderDetails());
        homeOrder.makePayment();
        System.out.println("Status: " + homeOrder.trackOrderStatus());

        System.out.println();

        PickupOrder pickupOrder =
                new PickupOrder(102, "Ravi", 300.00);

        System.out.println(pickupOrder.displayOrderDetails());
        pickupOrder.makePayment();
        System.out.println("Status: " + pickupOrder.trackOrderStatus());
    }
}