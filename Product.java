public class Product {

    int id;
    String name;
    double price;
    int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void displayProduct() {

        System.out.printf("%-10d %-15s %-10.2f %-10d%n",
                id, name, price, quantity);
    }
}