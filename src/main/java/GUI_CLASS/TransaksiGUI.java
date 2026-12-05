package GUI_CLASS;

import DataModelClass.Barang;
import DataModelClass.LaporanData;
import DataModelClass.LaporanItem;
import DataModelClass.Transaksi;
import DataStorage.DataManager;
import DataStructure.StackRiwayat;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TransaksiGUI {

    public static ObservableList<LaporanItem> daftarLaporan =
            FXCollections.observableArrayList();

    public static int totalPendapatan = 0;

    // Muat laporan dari file saat class pertama kali dipakai
    static {
        LaporanData.muat();
    }

    public void tampil(Stage stage) {

        Label judul =
                new Label("💳 TRANSAKSI PENJUALAN");

        judul.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        ComboBox<Barang> cbBarang =
                new ComboBox<>();

        cbBarang.setItems(
                BarangGUI.daftarBarang
        );

        cbBarang.setPromptText("Pilih Barang");
        cbBarang.setPrefWidth(300);
        cbBarang.setPrefHeight(40);

        cbBarang.setCellFactory(param ->
                new ListCell<>() {
                    @Override
                    protected void updateItem(
                            Barang item,
                            boolean empty) {

                        super.updateItem(item, empty);

                        if (empty || item == null)
                            setText(null);
                        else
                            setText(item.getNama());
                    }
                });

        cbBarang.setButtonCell(
                new ListCell<>() {
                    @Override
                    protected void updateItem(
                            Barang item,
                            boolean empty) {

                        super.updateItem(item, empty);

                        if (empty || item == null)
                            setText("Pilih Barang");
                        else
                            setText(item.getNama());
                    }
                });

        TextField txtJumlah =
                new TextField();

        txtJumlah.setPromptText("Jumlah Barang");

        txtJumlah.setPrefHeight(40);

        TextField txtBayar =
                new TextField();

        txtBayar.setPromptText("Uang Bayar");

        txtBayar.setPrefHeight(40);

        Label lblTotal =
                new Label("Total : Rp 0");

        lblTotal.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #FFF59D;"
        );

        Label lblKembalian =
                new Label("Kembalian : Rp 0");

        lblKembalian.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #A5D6A7;"
        );

        TextArea struk =
                new TextArea();

        struk.setEditable(false);

        struk.setPrefHeight(220);

        struk.setStyle(
                "-fx-font-family: Consolas;" +
                        "-fx-font-size: 13px;"
        );

        Button btnProses =
                new Button("💳 PROSES");

        Button btnKembali =
                new Button("⬅ KEMBALI");

        btnProses.setPrefSize(250,45);
        btnKembali.setPrefSize(250,45);

        btnProses.setStyle(
                "-fx-background-color: #43A047;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 15;"
        );

        btnKembali.setStyle(
                "-fx-background-color: #1E88E5;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 15;"
        );

        btnProses.setOnAction(e -> {

            try {

                Barang barang =
                        cbBarang.getValue();

                int jumlah =
                        Integer.parseInt(
                                txtJumlah.getText());

                int bayar =
                        Integer.parseInt(
                                txtBayar.getText());

                Transaksi transaksi =
                        new Transaksi(
                                barang,
                                jumlah);

                int total =
                        transaksi.getTotal();

                if (jumlah > barang.getStok()) {

                    Alert alert =
                            new Alert(
                                    Alert.AlertType.ERROR);

                    alert.setContentText(
                            "Stok tidak mencukupi!");

                    alert.show();

                    return;
                }

                if (bayar < total) {

                    Alert alert =
                            new Alert(
                                    Alert.AlertType.ERROR);

                    alert.setContentText(
                            "Uang pembayaran kurang!");

                    alert.show();
                    return;
                }

                int kembali =
                        bayar - total;

                // ===== CATAT STOK AWAL SEBELUM DIKURANGI =====
                int stokAwal =
                        barang.getStok();

                barang.setStok(
                        stokAwal - jumlah
                );

                DataManager.simpanBarang();

                // ===== TAMBAH KE LAPORAN =====
                daftarLaporan.add(
                        new LaporanItem(
                                barang.getNama(),
                                stokAwal,
                                jumlah,
                                barang.getStok()
                        )
                );

                lblTotal.setText(
                        "Total : Rp " + total);

                lblKembalian.setText(
                        "Kembalian : Rp " + kembali);

                String isiStruk =
                        """
                        =============================
                               STRUK PEMBELIAN
                        =============================

                        Barang   : %s
                        Harga    : Rp %d
                        Jumlah   : %d

                        -----------------------------
                        Total    : Rp %d
                        Bayar    : Rp %d
                        Kembali  : Rp %d
                        -----------------------------

                        Terima Kasih
                        =============================
                        """
                                .formatted(
                                        barang.getNama(),
                                        barang.getHarga(),
                                        jumlah,
                                        total,
                                        bayar,
                                        kembali
                                );

                struk.setText(
                        isiStruk);

                totalPendapatan += total;

                StackRiwayat.riwayat.push(
                        isiStruk);

                // ===== SIMPAN LAPORAN KE FILE =====
                LaporanData.simpan();

            }

            catch (Exception ex) {

                Alert alert =
                        new Alert(
                                Alert.AlertType.ERROR);

                alert.setContentText(
                        "Input tidak valid!");

                alert.show();
            }

        });

        btnKembali.setOnAction(e -> {

            DashboardGUI dashboard =
                    new DashboardGUI();

            dashboard.tampil(
                    stage,
                    "Admin");

        });

        VBox card =
                new VBox(
                        12,
                        judul,
                        cbBarang,
                        txtJumlah,
                        txtBayar,
                        btnProses,
                        lblTotal,
                        lblKembalian,
                        struk,
                        btnKembali
                );

        card.setAlignment(
                Pos.CENTER
        );

        card.setPadding(
                new Insets(25)
        );

        card.setMaxWidth(
                700
        );

        card.setStyle(
                "-fx-background-color: rgba(255,255,255,0.15);" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-radius: 25;" +
                        "-fx-border-color: rgba(255,255,255,0.3);" +
                        "-fx-border-width: 2;"
        );

        VBox root =
                new VBox(card);

        root.setAlignment(
                Pos.CENTER
        );

        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #0F2027, #203A43, #2C5364);"
        );

        Scene scene =
                new Scene(
                        root,
                        900,
                        700
                );

        stage.setTitle(
                "Transaksi Penjualan"
        );

        stage.setScene(scene);
        stage.show();
    }
}