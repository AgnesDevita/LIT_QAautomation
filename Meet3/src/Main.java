import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void displayProductMenu(ArrayList<Product> menu) {
        System.out.println("\n--- MENU BARANG U-MART ---");
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i));
        }
        System.out.println("--------------------------");
    }

    public static void printReceipt(ArrayList<Product> cart) {
        System.out.println("\n===================================");
        System.out.println("         STRUK BELANJA U-MART      ");
        System.out.println("===================================");

        if (cart.isEmpty()) {
            System.out.println("Tidak ada barang di keranjang.");
        } else {
            double total = 0;
            for (int i = 0; i < cart.size(); i++) {
                Product currentProduct = cart.get(i); // <-- .get()
                System.out.println((i + 1) + ". " + currentProduct);
                total += currentProduct.getPrice();
            }
            System.out.println("-----------------------------------");
            System.out.printf("Total Belanja: \t\tRp %,.0f\n", total);
        }
        System.out.println("===================================");
        System.out.println("   Terima kasih telah berbelanja!  \n");
    }

    public static void main(String[] args) {
        ArrayList<Product> productMenu = new ArrayList<>();
        productMenu.add(new Product("Roti Tawar Sariroti", 15000));
        productMenu.add(new Product("Matcha Silverqueen", 10000));
        productMenu.add(new Product("Teh Botol Sosro", 7000));
        productMenu.add(new Product("Milo", 22000));
        productMenu.add(new Product("Pocari Sachet", 9000));

        ArrayList<Product> shoppingCart = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n--- APLIKASI KASIR ---");
            System.out.println("1. Tambah Barang ke Keranjang");
            System.out.println("2. Hapus Barang dari Keranjang");
            System.out.println("3. Lihat Keranjang Belanja");
            System.out.println("0. Selesai dan Cetak Struk");
            System.out.print("Pilih menu: ");

            try {
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        displayProductMenu(productMenu);
                        System.out.print("Pilih nomor barang yang ingin ditambah (0 untuk batal): ");
                        int itemChoice = scanner.nextInt();
                        if (itemChoice > 0 && itemChoice <= productMenu.size()) {
                            Product selectedProduct = productMenu.get(itemChoice - 1);
                            shoppingCart.add(selectedProduct);
                            System.out.println("'" + selectedProduct.getName() + "' berhasil ditambahkan.");
                        }
                        break;
                    case 2:
                        if (shoppingCart.isEmpty()) {
                            System.out.println("Keranjang masih kosong.");
                            break;
                        }
                        System.out.println("Isi Keranjang Saat Ini:");
                        printReceipt(shoppingCart);
                        System.out.print("Pilih nomor barang yang ingin dihapus (0 untuk batal): ");
                        int removeChoice = scanner.nextInt();
                        if (removeChoice > 0 && removeChoice <= shoppingCart.size()) {
                            Product removedProduct = shoppingCart.remove(removeChoice - 1);
                            System.out.println("'" + removedProduct.getName() + "' berhasil dihapus.");
                        }
                        break;
                    case 3:
                        printReceipt(shoppingCart);
                        break;
                    case 0:
                        System.out.println("Menyelesaikan belanja...");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid. Coba lagi.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harap masukkan angka.");
                scanner.next();
            }
        }

        printReceipt(shoppingCart);

        scanner.close();
    }
}