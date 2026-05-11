import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class OrderSystem {
    private List<Order> orders = new ArrayList<>();

    public void addOrder(Order order) { orders.add(order); }

    public double calculateTotalValue() {
        return orders.stream().mapToDouble(Order::getTotalPrice).sum();
    }

    public double calculateAverageOrderValue() {
        return (orders.isEmpty()) ? 0 : calculateTotalValue() / orders.size();
    }

    public String getMostSoldProduct() {
        return orders.stream().flatMap(o -> o.items.stream())
                .collect(Collectors.groupingBy(i -> i.name, Collectors.summingInt(i -> i.quantity)))
                .entrySet().stream().max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey).orElse("Žádné");
    }

    public void exportToCsv(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("Datum,Jmeno,CelkovaCena");
            for (Order o : orders) {
                writer.printf("%tF,%s,%.2f\n", o.date, o.customer.name, o.getTotalPrice());
            }
        }
    }
}