package service;
import data.Order;

public class Delivery {
    public void processDelivery(Order order) {
        System.out.println("Delivery to: " + order.getAddress());
    }
}
