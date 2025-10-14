import java.util.List;

public class Ecommerce {
    public static void main(String[] args) {
        List<Product> catalog = List.of(
                new Book("Clean Code", 40000, "Robert C. Martin", 464),
                new Electronics("Noise-Canceling Headphones", 100000, "Acme", "NCX-100")
        );

        for (Product p : catalog) {
            System.out.println(p.getProductDetails());
        }

        double total = catalog.stream().mapToDouble(Product::getPrice).sum();
        System.out.printf("Total: $%.2f%n", total);
    }
}
