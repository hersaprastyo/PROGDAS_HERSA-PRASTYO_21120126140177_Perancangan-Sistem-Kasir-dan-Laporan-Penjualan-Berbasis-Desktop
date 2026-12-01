package org.example;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        LoginGUI login =
                new LoginGUI();

        login.tampil(stage);

        stage.setTitle(
                "Sistem Kasir Desktop");

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
