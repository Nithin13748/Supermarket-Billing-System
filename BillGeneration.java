import java.time.LocalDate;

public class BillGeneration {

    public static void generateBill(String customerName, Billing billing) {

        System.out.println("\n");
        System.out.println("==============================================");
        System.out.println("              SUPERMARKET BILL");
        System.out.println("==============================================");

        System.out.println("Customer Name : " + customerName);
        System.out.println("Bill Number   : " + (1000 + System.currentTimeMillis() % 9000));
        System.out.println("Date          : " + LocalDate.now());

        System.out.println("----------------------------------------------");

        System.out.printf("%-12s %-10s %-8s %-10s%n",
                "Product", "Price", "Qty", "Amount");

        System.out.println("----------------------------------------------");

        for (Billing.BillItem item : billing.getCart()) {

            System.out.printf("%-12s %-10.2f %-8d %-10.2f%n",
                    item.product.name,
                    item.product.price,
                    item.quantity,
                    item.getAmount());
        }

        System.out.println("----------------------------------------------");

        System.out.printf("Subtotal       : Rs. %.2f%n",
                billing.calculateTotal());

        System.out.printf("Discount (5%%)  : Rs. %.2f%n",
                billing.calculateDiscount());

        System.out.println("----------------------------------------------");

        System.out.printf("GRAND TOTAL    : Rs. %.2f%n",
                billing.getFinalAmount());

        System.out.println("==============================================");

        System.out.println("       THANK YOU FOR SHOPPING!");
        System.out.println("            VISIT AGAIN!");
        System.out.println("==============================================");
    }
}