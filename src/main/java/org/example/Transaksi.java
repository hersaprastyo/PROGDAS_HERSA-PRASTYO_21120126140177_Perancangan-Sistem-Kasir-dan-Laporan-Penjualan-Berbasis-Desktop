package org.example;

public class Transaksi {

    private Barang barang;
    private int jumlah;

    public Transaksi(Barang barang, int jumlah) {
        this.barang = barang;
        this.jumlah = jumlah;
    }

    public int getTotal() {
        return barang.getHarga() * jumlah;
    }

    public Barang getBarang() {
        return barang;
    }

    public int getJumlah() {
        return jumlah;
    }
}