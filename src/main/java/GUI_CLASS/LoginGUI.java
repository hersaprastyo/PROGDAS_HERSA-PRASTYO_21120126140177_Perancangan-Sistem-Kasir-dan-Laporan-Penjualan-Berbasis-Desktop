package GUI_CLASS;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginGUI {

    public void tampil(Stage stage) {

        Label judul =
                new Label("🛒 SISTEM KASIR");

        judul.setStyle(
                "-fx-font-size: 32px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label subJudul =
                new Label("Silakan login untuk melanjutkan");

        subJudul.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-text-fill: #E0E0E0;"
        );

        TextField txtUsername =
                new TextField();

        txtUsername.setPromptText("Username");
        txtUsername.setPrefHeight(40);
        txtUsername.setMaxWidth(300);

        PasswordField txtPassword =
                new PasswordField();

        txtPassword.setPromptText("Password");
        txtPassword.setPrefHeight(40);
        txtPassword.setMaxWidth(300);

        Button btnLogin =
                new Button("🔑 LOGIN");

        btnLogin.setPrefSize(250, 45);

        btnLogin.setStyle(
                "-fx-background-color: #43A047;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 15;"
        );

        // Aksi login (dipakai tombol dan tombol Enter)
        Runnable prosesLogin = () -> {

            String username =
                    txtUsername.getText().trim();

            String password =
                    txtPassword.getText();

            String role = null;

            if (username.equals("admin")
                    && password.equals("admin123")) {

                role = "Admin";

            } else if (username.equals("kasir")
                    && password.equals("kasir123")) {

                role = "Kasir";
            }

            if (role == null) {

                Alert alert =
                        new Alert(Alert.AlertType.ERROR);

                alert.setContentText(
                        "Username atau password salah!");

                alert.show();
                return;
            }

            DashboardGUI dashboard =
                    new DashboardGUI();

            dashboard.tampil(stage, role);
        };

        btnLogin.setOnAction(e -> prosesLogin.run());
        txtPassword.setOnAction(e -> prosesLogin.run());

        VBox card =
                new VBox(
                        15,
                        judul,
                        subJudul,
                        txtUsername,
                        txtPassword,
                        btnLogin
                );

        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(35));
        card.setMaxWidth(450);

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
                new Scene(root, 900, 700);

        stage.setTitle("Login Sistem Kasir");
        stage.setScene(scene);
        stage.show();
    }
}