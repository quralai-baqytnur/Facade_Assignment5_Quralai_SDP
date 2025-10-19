package service;
import data.Order;

public class Payment {
    public void processPayment(Order order) {
        String cardNumber = order.getCard();
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        System.out.println("Payment " + order.getAmount() + " from cart **** " + last4);
    }
}
