package facade;
import data.Order;
import service.Payment;
import service.Delivery;

public class Checkout {
    private final Payment payment = new Payment();
    private final Delivery delivery = new Delivery();

    public void checkout(Order order) {
        payment.processPayment(order);
        delivery.processDelivery(order);
        System.out.println("The order was successful placed");
    }
}

