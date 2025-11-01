package com.stark.duck.controllers;

import com.stark.duck.models.ProductModel;
import com.stark.duck.service.ProductService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.format.DateTimeFormatter;

public class ProductController {

    // 🔹 Seção "Informações Básicas"
    @FXML private TextField productName;
    @FXML private TextField productCode;
    @FXML private ComboBox<String> productCategory;
    @FXML private ComboBox<String> productSupplier;
    @FXML private TextArea productDescription;

    // 🔹 Seção "Estoque e Preço"
    @FXML private TextField productQuantity;
    @FXML private TextField productCost;
    @FXML private TextField productMinStock;
    @FXML private TextField productPrice;

    // 🔹 Seção "Informações Adicionais"
    @FXML private TextField productLocation;
    @FXML private DatePicker productEntryDate;
    @FXML private TextField productBarCode;

    // 🔹 Botão principal
    @FXML private Button addProduct;

    @FXML
    public void initialize() {
        // Exemplo: preencher categorias e fornecedores
        productCategory.getItems().addAll("Eletrônicos", "Alimentos", "Bebidas", "Limpeza");
        productSupplier.getItems().addAll("Fornecedor A", "Fornecedor B", "Fornecedor C");
    }

    @FXML
    public void registerProduct() {
        try {
            ProductModel pm = new ProductModel();
            pm.setName(productName.getText());
            pm.setCategory(productCategory.getValue());
            pm.setSupplier(productSupplier.getValue());
            pm.setDescription(productDescription.getText());
            pm.setQuantity(Integer.parseInt(productQuantity.getText()));
            pm.setCost(Double.parseDouble(productCost.getText()));
            pm.setMinStock(Integer.parseInt(productMinStock.getText()));
            pm.setPrice(Double.parseDouble(productPrice.getText()));
            pm.setLocation(productLocation.getText());
            pm.setEntryData(productEntryDate.getValue() != null
                    ? productEntryDate.getValue().format(DateTimeFormatter.ISO_LOCAL_DATE)
                    : null);
            pm.setBarCode(productBarCode.getText());

            // Como input/output não estão visíveis no FXML, assumimos valores iniciais:
            pm.setInput(pm.getQuantity());
            pm.setOutput(0);

            boolean success = ProductService.addProduct(pm);

            if (success) {
                showAlert("✅ Sucesso", "Produto cadastrado com sucesso!", Alert.AlertType.INFORMATION);
                clearFields();
            } else {
                showAlert("❌ Erro", "Falha ao cadastrar produto.", Alert.AlertType.ERROR);
            }

        } catch (NumberFormatException e) {
            showAlert("⚠️ Campos Inválidos", "Verifique os campos numéricos (quantidade, custo, preço, estoque mínimo).", Alert.AlertType.WARNING);
        }
    }

    private void clearFields() {
        productName.clear();
        productCode.clear();
        productCategory.getSelectionModel().clearSelection();
        productSupplier.getSelectionModel().clearSelection();
        productDescription.clear();
        productQuantity.clear();
        productCost.clear();
        productMinStock.clear();
        productPrice.clear();
        productLocation.clear();
        productEntryDate.setValue(null);
        productBarCode.clear();
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
