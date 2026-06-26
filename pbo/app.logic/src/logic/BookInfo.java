package logic;

public class BookInfo {

    private final String judul;
    private final double harga;
    private final int stok;
    private final String kategori;

    public BookInfo(String judul, double harga, int stok, String kategori) {
        this.judul = judul;
        this.harga = harga;
        this.stok = stok;
        this.kategori = kategori;
    }

    public String getJudul() {
        return judul;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public String getKategori() {
        return kategori;
    }
}
