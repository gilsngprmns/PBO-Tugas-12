package database;

import entity.buku;
import entity.kategori;
import java.util.ArrayList;
import java.util.List;

public class database {

    private static final List<buku> daftarBuku = new ArrayList<>();

    static {
        daftarBuku.add(new buku("Pemrograman Java", 100000, 10, new kategori("Pemrograman")));
        daftarBuku.add(new buku("Basis Data", 120000, 5, new kategori("Teknologi Informasi")));
        daftarBuku.add(new buku("Struktur Data", 90000, 8, new kategori("Komputer")));
        daftarBuku.add(new buku("Algoritma dan Pemrograman", 110000, 7, new kategori("Pemrograman")));
        daftarBuku.add(new buku("Jaringan Komputer", 95000, 4, new kategori("Teknologi Informasi")));
        daftarBuku.add(new buku("Sistem Operasi", 105000, 6, new kategori("Komputer")));
        daftarBuku.add(new buku("Rekayasa Perangkat Lunak", 130000, 3, new kategori("Teknologi Informasi")));
    }

    public static List<buku> getDaftarBuku() {
        return daftarBuku;
    }
}