package ui;

import logic.BookInfo;
import logic.BookService;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int pilihan = inputInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    showBookList();
                    break;
                case 2:
                    handlePurchase();
                    break;
                case 3:
                    System.out.println("Terima kasih, sampai jumpa!");
                    return;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== Sistem Manajemen Toko Buku Digital ===");
        System.out.println("1. Daftar Buku");
        System.out.println("2. Transaksi Pembelian");
        System.out.println("3. Keluar");
    }

    private static void showBookList() {
        List<BookInfo> books = BookService.getAllBooks();
        System.out.println("\nDaftar Buku yang Tersedia:");
        System.out.printf("%-3s %-25s %-12s %-8s %-15s%n", "No", "Judul", "Harga", "Stok", "Kategori");
        System.out.println("--------------------------------------------------------------------");
        int index = 1;
        for (BookInfo book : books) {
            System.out.printf("%-3d %-25s Rp%,10.0f %-8d %-15s%n", index++, book.getJudul(), book.getHarga(), book.getStok(), book.getKategori());
        }
    }

    private static void handlePurchase() {
        System.out.println("\n--- Transaksi Pembelian ---");
        showBookList();
        String title = inputString("Masukkan judul buku: ");
        int quantity = inputPositiveInt("Masukkan jumlah yang ingin dibeli: ");

        BookInfo book = BookService.findBookByTitle(title);
        if (book == null) {
            System.out.println("Buku tidak ditemukan.");
            return;
        }

        if (!BookService.isStockAvailable(book, quantity)) {
            System.out.println("Stok tidak mencukupi untuk pembelian ini.");
            return;
        }

        double discount = BookService.calculateDiscount(book, quantity);
        double totalPayment = BookService.calculateTotalPayment(book, quantity);

        System.out.println("\nRincian Pembelian:");
        System.out.println("Judul Buku  : " + book.getJudul());
        System.out.println("Kategori    : " + book.getKategori());
        System.out.println("Harga Satuan: " + formatRupiah(book.getHarga()));
        System.out.println("Jumlah      : " + quantity);
        System.out.println("Diskon      : " + formatRupiah(discount));
        System.out.println("Total Bayar : " + formatRupiah(totalPayment));

        boolean success = BookService.processPurchase(title, quantity);
        if (success) {
            System.out.println("Transaksi berhasil. Terima kasih atas pembeliannya!");
        } else {
            System.out.println("Transaksi gagal. Silakan coba lagi.");
        }
    }

    private static int inputInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Input tidak valid. Masukkan angka: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static int inputPositiveInt(String prompt) {
        int value;
        do {
            value = inputInt(prompt);
            if (value <= 0) {
                System.out.println("Masukkan harus lebih besar dari 0.");
            }
        } while (value <= 0);
        return value;
    }

    private static String formatRupiah(double amount) {
        return "Rp" + String.format("%,.0f", amount);
    }

    private static String inputString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
