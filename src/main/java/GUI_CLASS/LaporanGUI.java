package GUI_CLASS;

import DataModelClass.Barang;
import DataModelClass.LaporanData;
import DataModelClass.LaporanItem;
import DataStorage.DataManager;
import DataStructure.StackRiwayat;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LaporanGUI {

    public void tampil(Stage stage) {

        Label judul = new Label("📊 LAPORAN PENJUALAN");
        judul.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label lblLaporan = new Label("Laporan Stok Barang");
        lblLaporan.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        // ===== TABEL LAPORAN =====
        TableView<LaporanItem> tabel = new TableView<>();

        TableColumn<LaporanItem, String> colBarang =
                new TableColumn<>("Barang");
        colBarang.setCellValueFactory(
                new PropertyValueFactory<>("namaBarang"));
        colBarang.setPrefWidth(250);

        TableColumn<LaporanItem, Integer> colStokAwal =
                new TableColumn<>("Stok Awal");
        colStokAwal.setCellValueFactory(
                new PropertyValueFactory<>("stokAwal"));
        colStokAwal.setPrefWidth(150);

        TableColumn<LaporanItem, Integer> colTerjual =
                new TableColumn<>("Terjual");
        colTerjual.setCellValueFactory(
                new PropertyValueFactory<>("terjual"));
        colTerjual.setPrefWidth(150);

        TableColumn<LaporanItem, Integer> colStokAkhir =
                new TableColumn<>("Stok Akhir");
        colStokAkhir.setCellValueFactory(
                new PropertyValueFactory<>("stokAkhir"));
        colStokAkhir.setPrefWidth(150);

        tabel.getColumns().addAll(
                colBarang, colStokAwal, colTerjual, colStokAkhir
        );
        tabel.setItems(TransaksiGUI.daftarLaporan);
        tabel.setPrefHeight(250);

        // ===== TOTAL & JUMLAH =====
        Label total = new Label(
                "Total Pendapatan : Rp " + TransaksiGUI.totalPendapatan
        );
        total.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-text-fill: #FFF59D;" +
                        "-fx-font-weight: bold;"
        );

        Label jumlah = new Label(
                "Jumlah Transaksi : " + TransaksiGUI.daftarLaporan.size()
        );
        jumlah.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-text-fill: #A5D6A7;" +
                        "-fx-font-weight: bold;"
        );

        // ===== RIWAYAT (STACK) =====
        Label lblRiwayat = new Label("Riwayat Transaksi (Stack)");
        lblRiwayat.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        ListView<String> riwayat = new ListView<>();
        riwayat.getItems().setAll(StackRiwayat.riwayat);
        riwayat.setPrefHeight(200);

        // ===== TOMBOL =====
        Button btnUndo = new Button("↩ UNDO TRANSAKSI");
        Button btnRefresh = new Button("🔄 REFRESH");
        Button btnKembali = new Button("⬅ KEMBALI");

        btnUndo.setPrefSize(250, 45);
        btnRefresh.setPrefSize(250, 45);
        btnKembali.setPrefSize(250, 45);

        btnUndo.setStyle(
                "-fx-background-color: #FF7043;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 15;"
        );
        btnRefresh.setStyle(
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

        btnUndo.setOnAction(e -> {

            if (!StackRiwayat.riwayat.isEmpty()
                    && !TransaksiGUI.daftarLaporan.isEmpty()) {

                StackRiwayat.riwayat.pop();

                // ambil dan hapus baris laporan terakhir
                LaporanItem terakhir =
                        TransaksiGUI.daftarLaporan.remove(
                                TransaksiGUI.daftarLaporan.size() - 1
                        );

                // kembalikan stok barang dan kurangi total pendapatan
                for (Barang b : BarangGUI.daftarBarang) {

                    if (b.getNama().equals(terakhir.getNamaBarang())) {

                        b.setStok(
                                b.getStok() + terakhir.getTerjual()
                        );

                        TransaksiGUI.totalPendapatan -=
                                b.getHarga() * terakhir.getTerjual();

                        break;
                    }
                }

                DataManager.simpanBarang();
                LaporanData.simpan();

                riwayat.getItems().setAll(StackRiwayat.riwayat);

                total.setText(
                        "Total Pendapatan : Rp "
                                + TransaksiGUI.totalPendapatan
                );

                jumlah.setText(
                        "Jumlah Transaksi : "
                                + TransaksiGUI.daftarLaporan.size()
                );

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText(
                        "Transaksi terakhir berhasil dibatalkan"
                );
                alert.show();
            }
        });

        btnRefresh.setOnAction(e -> {

            total.setText(
                    "Total Pendapatan : Rp " + TransaksiGUI.totalPendapatan
            );

            jumlah.setText(
                    "Jumlah Transaksi : "
                            + TransaksiGUI.daftarLaporan.size()
            );

            riwayat.getItems().setAll(StackRiwayat.riwayat);
            LaporanData.simpan();
            tabel.refresh();
        });

        btnKembali.setOnAction(e -> {
            DashboardGUI dashboard = new DashboardGUI();
            dashboard.tampil(stage, "Admin");
        });

        // ===== LAYOUT =====
        VBox card = new VBox(
                12,
                judul,
                lblLaporan,
                tabel,
                total,
                jumlah,
                lblRiwayat,
                riwayat,
                btnUndo,
                btnRefresh,
                btnKembali
        );

        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(25));
        card.setMaxWidth(850);
        card.setStyle(
                "-fx-background-color: rgba(255,255,255,0.15);" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-radius: 25;" +
                        "-fx-border-color: rgba(255,255,255,0.3);" +
                        "-fx-border-width: 2;"
        );

        VBox root = new VBox(card);
        root.setAlignment(Pos.CENTER);
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #0F2027, #203A43, #2C5364);"
        );

        Scene scene = new Scene(root, 1000, 800);

        stage.setTitle("Laporan Penjualan");
        stage.setScene(scene);
        stage.show();
    }
}