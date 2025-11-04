package com.stark.duck.service;

import com.stark.duck.db.Database;
import com.stark.duck.models.SearchModel;
import com.stark.duck.models.ProductModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SearchService {

    public static List<ProductModel> searchText(SearchModel searchModel) {
        String sql = "SELECT * FROM PRODUCTS WHERE " +
                "name LIKE ? OR " +
                "category LIKE ? OR " +
                "supplier LIKE ? OR " +
                "description LIKE ? OR " +
                "bar_code LIKE ? OR " +
                "location LIKE ?";

        List<ProductModel> results = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String search = "%" + searchModel.getSearchText() + "%";

            for (int i = 1; i <= 6; i++) {
                stmt.setString(i, search);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ProductModel product = new ProductModel();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setInput(rs.getInt("input"));
                product.setCategory(rs.getString("category"));
                product.setSupplier(rs.getString("supplier"));
                product.setDescription(rs.getString("description"));
                product.setCost(rs.getDouble("cost"));
                product.setMinStock(rs.getInt("min_stock"));
                product.setLocation(rs.getString("location"));
                product.setEntryData(rs.getString("entry_data"));
                product.setBarCode(rs.getString("bar_code"));
                product.setOutput(rs.getInt("output"));
                product.setQuantity(rs.getInt("quantity"));
                product.setPrice(rs.getDouble("price"));

                results.add(product);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return results;
    }
}
