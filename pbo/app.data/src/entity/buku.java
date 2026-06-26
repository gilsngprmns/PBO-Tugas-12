package entity;

public class buku {

    private String judul;
    private double harga;
    private int stok;
    private kategori kategori;

    public buku(String judul, double harga, int stok, kategori kategori) {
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

    public void setStok(int stok) {
        this.stok = stok;
    }

    public kategori getKategori() {
        return kategori;
    }
}