package com.stark.duck.service;

import com.stark.duck.db.Database;
import com.stark.duck.models.ProductModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public final class ProductService {
    private static final Logger logger = Logger.getLogger(ProductService.class.getName());

    // CREATE
    public static boolean addProduct(ProductModel product) {
        String sql = """
            INSERT INTO products 
            (name, input, category, supplier, description, cost, min_stock, location,
             entry_data, bar_code, output, quantity, price)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, product.getName());
            stmt.setInt(2, product.getInput());
            stmt.setString(3, product.getCategory());
            stmt.setString(4, product.getSupplier());
            stmt.setString(5, product.getDescription());
            stmt.setDouble(6, product.getCost());
            stmt.setInt(7, product.getMinStock());
            stmt.setString(8, product.getLocation());
            stmt.setString(9, product.getEntryData());
            stmt.setString(10, product.getBarCode());
            stmt.setInt(11, product.getOutput());
            stmt.setInt(12, product.getQuantity());
            stmt.setDouble(13, product.getPrice());

            stmt.executeUpdate();
            logger.info("✅ Product inserted: " + product.getName());
            return true;

        } catch (SQLException e) {
            logger.log(java.util.logging.Level.SEVERE, "❌ Failed to insert product", e);
            return false;
        }
    }

    // READ (by ID)
    public static ProductModel getProduct(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return extractProduct(rs);
            }

        } catch (SQLException e) {
            logger.log(java.util.logging.Level.SEVERE, "❌ Failed to read product", e);
        }
        return null;
    }

    // READ (all)
    public static List<ProductModel> getAllProducts() {
        List<ProductModel> list = new ArrayList<>();
        String sql = "SELECT * FROM products";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(extractProduct(rs));
            }

            logger.info("✅ Loaded " + list.size() + " products from database.");

        } catch (SQLException e) {
            logger.log(java.util.logging.Level.SEVERE, "❌ Failed to load all products", e);
        }
        return list;
    }

    // UPDATE
    public static boolean updateProduct(ProductModel product) {
        String sql = """
            UPDATE products SET
                name=?, input=?, category=?, supplier=?, description=?, cost=?, 
                min_stock=?, location=?, entry_data=?, bar_code=?, 
                output=?, quantity=?, price=?
            WHERE id=?
        """;

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, product.getName());
            stmt.setInt(2, product.getInput());
            stmt.setString(3, product.getCategory());
            stmt.setString(4, product.getSupplier());
            stmt.setString(5, product.getDescription());
            stmt.setDouble(6, product.getCost());
            stmt.setInt(7, product.getMinStock());
            stmt.setString(8, product.getLocation());
            stmt.setString(9, product.getEntryData());
            stmt.setString(10, product.getBarCode());
            stmt.setInt(11, product.getOutput());
            stmt.setInt(12, product.getQuantity());
            stmt.setDouble(13, product.getPrice());
            stmt.setInt(14, product.getId());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                logger.info("✅ Product updated: " + product.getName());
                return true;
            }

        } catch (SQLException e) {
            logger.log(java.util.logging.Level.SEVERE, "❌ Failed to update product", e);
        }
        return false;
    }

    // DELETE
    public static boolean deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                logger.info("🗑️ Product deleted (id=" + id + ")");
                return true;
            }

        } catch (SQLException e) {
            logger.log(java.util.logging.Level.SEVERE, "❌ Failed to delete product", e);
        }
        return false;
    }

    // Helper — extrai um objeto ProductModel do ResultSet
    private static ProductModel extractProduct(ResultSet rs) throws SQLException {
        ProductModel pm = new ProductModel();
        pm.setId(rs.getInt("id"));
        pm.setName(rs.getString("name"));
        pm.setInput(rs.getInt("input"));
        pm.setCategory(rs.getString("category"));
        pm.setSupplier(rs.getString("supplier"));
        pm.setDescription(rs.getString("description"));
        pm.setCost(rs.getDouble("cost"));
        pm.setMinStock(rs.getInt("min_stock"));
        pm.setLocation(rs.getString("location"));
        pm.setEntryData(rs.getString("entry_data"));
        pm.setBarCode(rs.getString("bar_code"));
        pm.setOutput(rs.getInt("output"));
        pm.setQuantity(rs.getInt("quantity"));
        pm.setPrice(rs.getDouble("price"));
        return pm;
    }
    
}
