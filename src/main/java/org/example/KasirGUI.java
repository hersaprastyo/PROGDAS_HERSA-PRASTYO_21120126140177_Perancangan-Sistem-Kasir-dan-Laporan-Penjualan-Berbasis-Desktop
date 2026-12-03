package org.example;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KasirGUI {

    public void start(Stage stage) {

        Label judul = new Label("SISTEM KASIR DESKTOP");

        TextField txtBarang = new TextField();
        txtBarang.setPromptText("Nama Barang");

        TextField txtHarga = new TextField();
        txtHarga.setPromptText("Harga");

        TextField txtJumlah = new TextField();
        txtJumlah.setPromptText("Jumlah");

        Button btnHitung = new Button("Proses");

        TextArea hasil = new TextArea();
        hasil.setEditable(false);

        btnHitung.setOnAction(e -> {
            try {
                String nama = txtBarang.getText();
                int harga = Integer.parseInt(txtHarga.getText());
                int jumlah = Integer.parseInt(txtJumlah.getText());

                Barang barang = new Barang(nama, harga);
                Transaksi transaksi = new Transaksi(barang, jumlah);

                hasil.setText(
                        "=== STRUK PEMBELIAN ===\n" +
                                "Barang : " + barang.getNama() + "\n" +
                                "Harga : Rp" + barang.getHarga() + "\n" +
                                "Jumlah : " + jumlah + "\n" +
                                "Total : Rp" + transaksi.getTotal()
                );

            } catch (NumberFormatException ex) {
                hasil.setText("Harga dan jumlah harus berupa angka!");
            }
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));

        root.getChildren().addAll(
                judul,
                txtBarang,
                txtHarga,
                txtJumlah,
                btnHitung,
                hasil
        );

        Scene scene = new Scene(root, 400, 350);

        stage.setTitle("Sistem Kasir");
        stage.setScene(scene);
        stage.show();
    }
}