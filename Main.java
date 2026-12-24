import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("       SUPERMARKET BILLING SYSTEM");
            System.out.println("====================================");

            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Generate Bill");
            System.out.println("4. Exit");

            System.out.println("====================================");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Product Name: ");
                    String name = sc.next();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    if (price <= 0 || quantity <= 0) {
                        System.out.println("Invalid price or quantity!");
                        break;
                    }

                    Product p = new Product(id, name, price, quantity);

                    ProductManagement.addProduct(p);

                    break;

                case 2:

                    ProductManagement.displayProducts();

                    break;

                case 3:

                    System.out.print("Enter Customer Name: ");
                    String customer = sc.next();

                    Billing billing = new Billing();

                    String more;

                    do {

                        ProductManagement.displayProducts();

                        System.out.print("Enter Product ID: ");
                        int productId = sc.nextInt();

                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();

                        billing.addToCart(productId, qty);

                        System.out.print("Add another product? (Y/N): ");
                        more = sc.next();

                    } while (more.equalsIgnoreCase("Y"));

                    if (!billing.getCart().isEmpty()) {

                        BillGeneration.generateBill(customer, billing);

                    } else {

                        System.out.println("No products added to bill!");
                    }

                    break;

                case 4:

                    System.out.println("Thank you! Application Closed.");

                    break;

                default:

                    System.out.println("Invalid Choice! Try Again.");

            }

        } while (choice != 4);

        sc.close();
    }
}