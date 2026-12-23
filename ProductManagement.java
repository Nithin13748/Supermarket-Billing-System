import java.util.ArrayList;

public class ProductManagement {

    static ArrayList<Product> products = new ArrayList<>();

    // Default products
    static {
        products.add(new Product(101, "Rice", 60, 10));
        products.add(new Product(102, "Sugar", 45, 20));
        products.add(new Product(103, "Milk", 30, 15));
        products.add(new Product(104, "Oil", 150, 8));
        products.add(new Product(105, "Biscuit", 20, 25));
    }

    // Add product
    public static void addProduct(Product p) {

        if (findProduct(p.id) != null) {
            System.out.println("Product ID already exists!");
            return;
        }

        products.add(p);

        System.out.println("Product Added Successfully!");
    }

    // Display products
    public static void displayProducts() {

        System.out.println("\n========== PRODUCT LIST ==========");

        System.out.printf("%-10s %-15s %-10s %-10s%n",
                "ID", "NAME", "PRICE", "STOCK");

        for (Product p : products) {
            p.displayProduct();
        }

        System.out.println("==================================");
    }

    // Search product
    public static Product findProduct(int id) {

        for (Product p : products) {

            if (p.id == id) {
                return p;
            }
        }

        return null;
    }
}