package GUI_CLASS;

import DataModelClass.Barang;
import DataStorage.DataManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BarangGUI {

    public static ObservableList<Barang> daftarBarang =
            FXCollections.observableArrayList(
                    new Barang("B001", "Sepatu", 85000, 20),
                    new Barang("B002", "Tas", 120000, 15),
                    new Barang("B003", "Kaos", 50000, 50)
            );

    public void tampil(Stage stage) {

        Label judul =
                new Label("📦 DATA BARANG");

        judul.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        TableView<Barang> table =
                new TableView<>();

        TableColumn<Barang,String> colKode =
                new TableColumn<>("Kode");

        colKode.setCellValueFactory(
                new PropertyValueFactory<>("kode"));

        TableColumn<Barang,String> colNama =
                new TableColumn<>("Nama");

        colNama.setCellValueFactory(
                new PropertyValueFactory<>("nama"));

        TableColumn<Barang,Integer> colHarga =
                new TableColumn<>("Harga");

        colHarga.setCellValueFactory(
                new PropertyValueFactory<>("harga"));

        TableColumn<Barang,Integer> colStok =
                new TableColumn<>("Stok");

        colStok.setCellValueFactory(
                new PropertyValueFactory<>("stok"));

        table.getColumns().addAll(
                colKode,
                colNama,
                colHarga,
                colStok
        );

        table.setItems(daftarBarang);

        table.setPrefHeight(300);

        TextField txtKode = new TextField();
        txtKode.setPromptText("Kode Barang");

        TextField txtNama = new TextField();
        txtNama.setPromptText("Nama Barang");

        TextField txtHarga = new TextField();
        txtHarga.setPromptText("Harga");

        TextField txtStok = new TextField();
        txtStok.setPromptText("Stok");

        txtKode.setStyle("-fx-background-radius: 10;");
        txtNama.setStyle("-fx-background-radius: 10;");
        txtHarga.setStyle("-fx-background-radius: 10;");
        txtStok.setStyle("-fx-background-radius: 10;");

        Button btnTambah =
                new Button("➕ Tambah");

        Button btnHapus =
                new Button("🗑 Hapus");

        Button btnKembali =
                new Button("⬅ Kembali");

        btnTambah.setStyle(
                "-fx-background-color: #4CAF50;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 15;"
        );

        btnHapus.setStyle(
                "-fx-background-color: #E53935;" +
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

        btnTambah.setPrefWidth(200);
        btnHapus.setPrefWidth(200);
        btnKembali.setPrefWidth(200);

        btnTambah.setOnAction(e -> {

            try {

                Barang barang =
                        new Barang(
                                txtKode.getText(),
                                txtNama.getText(),
                                Integer.parseInt(txtHarga.getText()),
                                Integer.parseInt(txtStok.getText())
                        );

                daftarBarang.add(barang);

                DataManager.simpanBarang();

                txtKode.clear();
                txtNama.clear();
                txtHarga.clear();
                txtStok.clear();

            }
            catch (Exception ex) {

                Alert alert =
                        new Alert(Alert.AlertType.ERROR);

                alert.setContentText(
                        "Input tidak valid!");

                alert.show();
            }

        });

        btnHapus.setOnAction(e -> {

            Barang selected =
                    table.getSelectionModel()
                            .getSelectedItem();

            if (selected != null) {
                daftarBarang.remove(selected);
            }
            DataManager.simpanBarang();

        });

        btnKembali.setOnAction(e -> {

            DashboardGUI dashboard =
                    new DashboardGUI();

            dashboard.tampil(stage, "Admin");

        });

        VBox card =
                new VBox(
                        12,
                        judul,
                        table,
                        txtKode,
                        txtNama,
                        txtHarga,
                        txtStok,
                        btnTambah,
                        btnHapus,
                        btnKembali
                );

        card.setAlignment(Pos.CENTER);

        card.setPadding(
                new Insets(25)
        );

        card.setMaxWidth(800);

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
                        1000,
                        750
                );

        stage.setTitle("Data Barang");
        stage.setScene(scene);
        stage.show();
    }
}