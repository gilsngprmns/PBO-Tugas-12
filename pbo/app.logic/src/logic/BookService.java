package logic;

import database.database;
import entity.buku;
import java.util.ArrayList;
import java.util.List;

public class BookService {

    public static List<BookInfo> getAllBooks() {
        List<BookInfo> bookInfoList = new ArrayList<>();
        for (buku buku : database.getDaftarBuku()) {
            bookInfoList.add(convertToInfo(buku));
        }
        return bookInfoList;
    }

    public static BookInfo findBookByTitle(String title) {
        if (title == null) {
            return null;
        }
        title = title.trim();
        for (buku buku : database.getDaftarBuku()) {
            if (buku.getJudul().equalsIgnoreCase(title)) {
                return convertToInfo(buku);
            }
        }
        return null;
    }

    public static boolean isStockAvailable(BookInfo bookInfo, int quantity) {
        return bookInfo != null && quantity > 0 && bookInfo.getStok() >= quantity;
    }

    public static double calculateDiscount(BookInfo bookInfo, int quantity) {
        if (bookInfo == null || quantity <= 0) {
            return 0;
        }

        double total = bookInfo.getHarga() * quantity;
        if (quantity >= 5) {
            return total * 0.15;
        }
        if (quantity >= 3) {
            return total * 0.10;
        }
        return 0;
    }

    public static double calculateTotalPayment(BookInfo bookInfo, int quantity) {
        if (bookInfo == null || quantity <= 0) {
            return 0;
        }
        double subtotal = bookInfo.getHarga() * quantity;
        double discount = calculateDiscount(bookInfo, quantity);
        return subtotal - discount;
    }

    public static boolean processPurchase(String title, int quantity) {
        if (quantity <= 0) {
            return false;
        }
        buku buku = findEntityBookByTitle(title);
        if (buku == null || buku.getStok() < quantity) {
            return false;
        }
        buku.setStok(buku.getStok() - quantity);
        return true;
    }

    private static buku findEntityBookByTitle(String title) {
        if (title == null) {
            return null;
        }
        title = title.trim();
        for (buku buku : database.getDaftarBuku()) {
            if (buku.getJudul().equalsIgnoreCase(title)) {
                return buku;
            }
        }
        return null;
    }

    private static BookInfo convertToInfo(buku buku) {
        if (buku == null) {
            return null;
        }
        String kategori = buku.getKategori() != null ? buku.getKategori().getNamaKategori() : "Umum";
        return new BookInfo(buku.getJudul(), buku.getHarga(), buku.getStok(), kategori);
    }
}
