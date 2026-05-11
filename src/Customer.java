public class Customer {
    public String name, email;
    public Customer(String name, String email) throws ValidationException {
        if (name == null || name.isEmpty()) throw new ValidationException("Jméno nesmí být prázdné");
        if (!email.contains("@") || !(email.endsWith(".cz") || email.endsWith(".com")))
            throw new ValidationException("Špatný formát emailu");
        this.name = name;
        this.email = email;
    }
}