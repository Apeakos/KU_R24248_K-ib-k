public class Item {
    public String name;
    public double price;
    public int quantity;
    public Item(String name, double price, int quantity) throws ValidationException {
        if (name == null || name.length() < 3) throw new ValidationException("Název produktu musí mít aspoň 3 znaky");
        if (price < 0 || quantity < 0) throw new ValidationException("Záporné hodnoty nejsou povoleny");
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}