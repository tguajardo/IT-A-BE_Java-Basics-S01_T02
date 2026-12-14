package cat.itacademy.s01.t02.level1;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger LOG = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        Sale sale = new Sale();

        try {
            sale.calculateTotal();
        } catch (EmptySaleException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println(e);

            //Log4j2 test
            LOG.warn("Error: {}", e.getMessage());
        }

        sale.addProduct(new Product("Laptop", 1200));
        sale.addProduct(new Product("Mouse", 25));
        sale.addProduct(new Product("Keyboard", 60));

        try {
            sale.calculateTotal();
            System.out.println("Total sale: " + sale.getTotalPrice() + " €");
        } catch (EmptySaleException e) {
            System.out.println(e.getMessage());

            //Log4j2 test
            LOG.warn("Error: {}", e.getMessage());
        }

        try {
            System.out.println(sale.getProducts().get(10));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Index error: " + e.getMessage());
            System.out.println(e);

            //Log4j2 test
            LOG.error("Index error: {}", e.getMessage(), e);
        }
    }
}
