package org.example;

public class LaporanHarian extends Laporan {

    private String isi;

    public LaporanHarian(String isi) {
        this.isi = isi;
    }

    @Override
    public String cetak() {
        return isi;
    }
}