package com.stark.duck.controllers;

import com.stark.duck.models.ProductModel;
import com.stark.duck.models.SearchModel;
import com.stark.duck.service.ProductService;
import com.stark.duck.service.SearchService;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MainController {
    private static final Logger logger = Logger.getLogger(MainController.class.getName());
    private Stage newProductStage;

    @FXML private TableView<ProductModel> tabelaProdutos;
    @FXML private TableColumn<ProductModel, Integer> colId;
    @FXML private TableColumn<ProductModel, String> colName;
    @FXML private TableColumn<ProductModel, Integer> colInput;
    @FXML private TableColumn<ProductModel, Integer> colOutput;
    @FXML private TableColumn<ProductModel, Integer> colQuantity;
    @FXML private TableColumn<ProductModel, Float> colPrice;
    @FXML private TextField campoPesquisa;
    private final ProductService productService = new ProductService();
    private Timeline refreshTimeline;
    private boolean search = false;
    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colInput.setCellValueFactory(new PropertyValueFactory<>("input"));
        colOutput.setCellValueFactory(new PropertyValueFactory<>("output"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

        refreshTable();
        startAutoRefresh();
        logger.info("Tabela inicializada com atualização automática.");
    }

    private void startAutoRefresh() {
        refreshTimeline = new Timeline(
                new KeyFrame(Duration.seconds(5), e -> refreshTable()) // atualiza a cada 5 segundos
        );
        refreshTimeline.setCycleCount(Timeline.INDEFINITE);
        refreshTimeline.play();
    }

    public void refreshTable() {
        // se estiver em modo de busca, não atualiza automaticamente
        if (search) {
            logger.info("Atualização automática pausada (modo de busca ativo).");
            return;
        }

        ObservableList<ProductModel> listProducts =
                FXCollections.observableArrayList(productService.getAllProducts());
        tabelaProdutos.setItems(listProducts);
        logger.info("Tabela atualizada automaticamente.");
    }
    public void search() {
        String texto = campoPesquisa.getText();

        // se o campo estiver vazio, desativa o modo busca e recarrega tabela normal
        if (texto == null || texto.trim().isEmpty()) {
            search = false;
            refreshTable();
            return;
        }

        // caso contrário, faz a busca
        SearchModel searchModel = new SearchModel(texto);
        List<ProductModel> products = SearchService.searchText(searchModel);
        ObservableList<ProductModel> observableProducts = FXCollections.observableArrayList(products);
        tabelaProdutos.setItems(observableProducts);
        search = true;
        logger.info("Busca executada: \"" + texto + "\"");
    }

    @FXML
    public void openNewProducts() {
        openNewStageSafe("/NewProductMenu.fxml", "Adicionar Produto", 800, 600,
                () -> newProductStage, nps -> newProductStage = nps);
    }

    private void openNewStageSafe(String fxmlPath, String title, int w, int h,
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
