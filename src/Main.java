import data.Order;
import facade.Checkout;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.setAmount(5000);
        order.setCard("4111111111111111");
        order.setAddress("Astana, UlyDala 1");

        Checkout facade = new Checkout();
        facade.checkout(order);
    }
}
