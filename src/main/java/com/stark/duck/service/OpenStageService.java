package com.stark.duck.service;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OpenStageService {

    private static final Logger logger = Logger.getLogger(OpenStageService.class.getName());

    public void openNewStageSafe(String fxmlPath, String title, int w, int h,
                                  Supplier<Stage> getter, Consumer<Stage> setter) {
        try {
            Stage existing = getter.get();
            if (existing != null && existing.isShowing()) {
                existing.toFront();
                return;
            }
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root, w, h));
            setter.accept(stage);
            stage.setOnHidden(e -> setter.accept(null));
            stage.show();

            logger.info("Janela aberta: " + title);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erro ao abrir janela: " + title, e);
        }
    }
}
