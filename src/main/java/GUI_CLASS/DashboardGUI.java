package GUI_CLASS;

import DataStructure.QueuePelanggan;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardGUI {

    public void tampil(Stage stage, String role) {

        Label judul =
                new Label("🛒 SISTEM KASIR");

        judul.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label lblRole =
                new Label("Login Sebagai : " + role);

        lblRole.setStyle(
                "-fx-font-size: 15px;" +
                        "-fx-text-fill: #E3F2FD;"
        );

        Button btnBarang =
                new Button(
                        "📦 DATA BARANG\nKelola Stok Barang"
                );

        Button btnTransaksi =
                new Button(
                        "💳 TRANSAKSI\nProses Penjualan"
                );

        Button btnLaporan =
                new Button(
                        "📊 LAPORAN\nRekap Pendapatan"
                );

        Button btnTambahAntrian =
                new Button(
                        "➕ ANTRIAN\nTambah Pelanggan"
                );

        Button btnLayani =
                new Button(
                        "👤 LAYANI\nPelanggan Berikutnya"
                );

        Button btnLogout =
                new Button(
                        "🚪 LOGOUT\nKeluar Sistem"
                );

        Label lblAntrian =
                new Label(
                        "Jumlah Antrian : 0"
                );

        lblAntrian.setStyle(
                "-fx-text-fill: #FFF59D;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;"
        );

        String styleButton =
                "-fx-background-color: rgba(255,255,255,0.25);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-radius: 20;" +
                        "-fx-border-color: rgba(255,255,255,0.4);" +
                        "-fx-border-width: 1.5;" +
                        "-fx-cursor: hand;";

        btnBarang.setStyle(styleButton);
        btnTransaksi.setStyle(styleButton);
        btnLaporan.setStyle(styleButton);
        btnTambahAntrian.setStyle(styleButton);
        btnLayani.setStyle(styleButton);
        btnLogout.setStyle(styleButton);

        btnBarang.setPrefSize(300, 70);
        btnTransaksi.setPrefSize(300, 70);
        btnLaporan.setPrefSize(300, 70);
        btnTambahAntrian.setPrefSize(300, 70);
        btnLayani.setPrefSize(300, 70);
        btnLogout.setPrefSize(300, 70);

        btnBarang.setOnAction(e -> {
            new BarangGUI().tampil(stage);
        });

        btnTransaksi.setOnAction(e -> {
            new TransaksiGUI().tampil(stage);
        });

        btnLaporan.setOnAction(e -> {
            new LaporanGUI().tampil(stage);
        });

        btnTambahAntrian.setOnAction(e -> {

            QueuePelanggan.tambahAntrian();

            lblAntrian.setText(
                    "Jumlah Antrian : "
                            + QueuePelanggan.antrian.size()
            );

        });

        btnLayani.setOnAction(e -> {

            String pelanggan =
                    QueuePelanggan.antrian.poll();

            if (pelanggan != null) {

                lblAntrian.setText(
                        "Sedang Dilayani : "
                                + pelanggan
                );

            } else {

                lblAntrian.setText(
                        "Tidak ada antrian"
                );
            }

        });

        btnLogout.setOnAction(e -> {
            new LoginGUI().tampil(stage);
        });

        VBox card =
                new VBox(
                        15,
                        judul,
                        lblRole,
                        btnBarang,
                        btnTransaksi,
                        btnLaporan,
                        btnTambahAntrian,
                        btnLayani,
                        lblAntrian,
                        btnLogout
                );

        card.setAlignment(Pos.CENTER);

        card.setPadding(new Insets(30));

        card.setMaxWidth(400);

        card.setStyle(
                "-fx-background-color: rgba(255,255,255,0.15);" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-radius: 25;" +
                        "-fx-border-color: rgba(255,255,255,0.3);" +
                        "-fx-border-width: 2;"
        );

        VBox root =
                new VBox(card);

        root.setAlignment(Pos.CENTER);

        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #0F2027, #203A43, #2C5364);"
        );

        Scene scene =
                new Scene(
                        root,
                        800,
                        700
                );

        stage.setTitle(
                "Dashboard Sistem Kasir"
        );

        stage.setScene(scene);
        stage.show();
    }
}