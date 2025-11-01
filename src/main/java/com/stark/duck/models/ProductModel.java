package com.stark.duck.models;

public class ProductModel {
    private Integer id;
    private String name;
    private Integer input;
    private String category;
    private String supplier;
    private String description;
    private Double cost;
    private Integer minStock;
    private String location;
    private String entryData;
    private String barCode;
    private Integer output;
    private Integer quantity;
    private Double price;

    public ProductModel() {}

    public ProductModel(Integer id, String name, Integer input, String category, String supplier,
                        String description, Double cost, Integer minStock, String location,
                        String entryData, String barCode, Integer output, Integer quantity, Double price) {
        this.id = id;
        this.name = name;
        this.input = input;
        this.category = category;
        this.supplier = supplier;
        this.description = description;
        this.cost = cost;
        this.minStock = minStock;
        this.location = location;
        this.entryData = entryData;
        this.barCode = barCode;
        this.output = output;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters e Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getInput() { return input; }
    public void setInput(Integer input) { this.input = input; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getCost() { return cost; }
    public void setCost(Double cost) { this.cost = cost; }

    public Integer getMinStock() { return minStock; }
    public void setMinStock(Integer minStock) { this.minStock = minStock; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getEntryData() { return entryData; }
    public void setEntryData(String entryData) { this.entryData = entryData; }

    public String getBarCode() { return barCode; }
    public void setBarCode(String barCode) { this.barCode = barCode; }

    public Integer getOutput() { return output; }
    public void setOutput(Integer output) { this.output = output; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
