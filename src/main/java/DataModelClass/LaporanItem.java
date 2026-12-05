package DataModelClass;

public class LaporanItem {

    private String namaBarang;
    private int stokAwal;
    private int terjual;
    private int stokAkhir;

    public LaporanItem(
            String namaBarang,
            int stokAwal,
            int terjual,
            int stokAkhir) {

        this.namaBarang = namaBarang;
        this.stokAwal = stokAwal;
        this.terjual = terjual;
        this.stokAkhir = stokAkhir;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public int getStokAwal() {
        return stokAwal;
    }

    public int getTerjual() {
        return terjual;
    }

    public int getStokAkhir() {
        return stokAkhir;
    }
}
