import java.util.Date;
import java.util.List;

public class Order {
    public Date date;
    public Customer customer;
    public List<Item> items;

    public Order(Date date, Customer customer, List<Item> items) {
        this.date = date;
        this.customer = customer;
        this.items = items;
    }

    public double getTotalPrice() {
        return items.stream().mapToDouble(i -> i.price * i.quantity).sum();
    }
}