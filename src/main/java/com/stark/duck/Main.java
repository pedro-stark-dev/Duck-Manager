package com.stark.duck;

import com.stark.duck.db.Database;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Database.createTable();
        Parent root = FXMLLoader.load(getClass().getResource("/MainScreen.fxml"));
        Scene scene = new Scene(root, 1600, 900);
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
