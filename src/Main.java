import java.util.*;

public class Main {
    public static void main(String[] args) {
        OrderSystem system = new OrderSystem();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Přidat objednávku | 2. Statistiky | 3. Export CSV | 4. Konec");
            String volba = sc.nextLine();
            if (volba.equals("4")) break;

            if (volba.equals("1")) {
                try {
                    System.out.print("Jméno: "); String jm = sc.nextLine();
                    System.out.print("Email: "); String em = sc.nextLine();
                    Customer c = new Customer(jm, em);
                    System.out.print("Produkt (min 3 znaky): "); String pn = sc.nextLine();
                    System.out.print("Cena: "); double pr = Double.parseDouble(sc.nextLine());
                    System.out.print("Množství: "); int q = Integer.parseInt(sc.nextLine());
                    List<Item> it = new ArrayList<>(); it.add(new Item(pn, pr, q));
                    system.addOrder(new Order(new Date(), c, it));
                    System.out.println("Objednávka přidána.");
                } catch (Exception e) { System.out.println("Chyba: " + e.getMessage()); }
            } else if (volba.equals("2")) {
                System.out.println("Celkem: " + system.calculateTotalValue());
                System.out.println("Průměr: " + system.calculateAverageOrderValue());
                System.out.println("Nejprodávanější: " + system.getMostSoldProduct());
            } else if (volba.equals("3")) {
                try { system.exportToCsv("objednavky.csv"); System.out.println("Export hotov."); }
                catch (Exception e) { System.out.println("Chyba exportu."); }
            }
        }
    }
}