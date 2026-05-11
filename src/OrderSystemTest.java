import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class OrderSystemTest {

    @Test
    void testTotalValue() throws ValidationException {
        OrderSystem os = new OrderSystem();
        Customer c = new Customer("Vašek", "vasek@seznam.cz");

        List<Item> items = new ArrayList<>();
        items.add(new Item("Kniha", 100.0, 2)); // 200
        items.add(new Item("Pero", 50.0, 1));   // 50

        os.addOrder(new Order(new Date(), c, items));

        assertEquals(250.0, os.calculateTotalValue(), "Celková hodnota by měla být 250");
    }

    @Test
    void testAverageOrderValue() throws ValidationException {
        OrderSystem os = new OrderSystem();
        Customer c = new Customer("Vašek", "vasek@seznam.cz");

        List<Item> items1 = new ArrayList<>();
        items1.add(new Item("Kniha", 100.0, 1)); // 100
        os.addOrder(new Order(new Date(), c, items1));

        List<Item> items2 = new ArrayList<>();
        items2.add(new Item("Kniha", 200.0, 1)); // 200
        os.addOrder(new Order(new Date(), c, items2));

        // (100 + 200) / 2 = 150
        assertEquals(150.0, os.calculateAverageOrderValue(), "Průměr by měl být 150");
    }

    @Test
    void testMostSoldProduct() throws ValidationException {
        OrderSystem os = new OrderSystem();
        Customer c = new Customer("Vašek", "vasek@email.cz");

        List<Item> items1 = new ArrayList<>();
        items1.add(new Item("Kniha", 100.0, 5));
        os.addOrder(new Order(new Date(), c, items1));

        List<Item> items2 = new ArrayList<>();
        items2.add(new Item("Pero", 10.0, 10));
        os.addOrder(new Order(new Date(), c, items2));

        assertEquals("Pero", os.getMostSoldProduct(), "Nejvíce prodávané by mělo být Pero");
    }
}