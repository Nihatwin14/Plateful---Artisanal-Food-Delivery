package com.foodorder.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrderItem {
    private String menuItemId;
    private String name;
    private double price;
    private int quantity;
    private String imageUrl;
    private List<String> customizations = new ArrayList<>();
    private Map<String, Object> nutrition = new LinkedHashMap<>();
    private String dietaryTarget;
    private String specialInstructions;
    private double addOnPrice;

    public OrderItem() {}

    public OrderItem(String menuItemId, String name, double price, int quantity) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public OrderItem(String menuItemId, String name, double price, int quantity, String imageUrl) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.imageUrl = imageUrl;
    }

    public OrderItem(String menuItemId, String name, double price, int quantity, String imageUrl,
                     List<String> customizations, Map<String, Object> nutrition,
                     String dietaryTarget, String specialInstructions, double addOnPrice) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.imageUrl = imageUrl;
        this.customizations = customizations != null ? customizations : new ArrayList<>();
        this.nutrition = nutrition != null ? nutrition : new LinkedHashMap<>();
        this.dietaryTarget = dietaryTarget;
        this.specialInstructions = specialInstructions;
        this.addOnPrice = addOnPrice;
    }

    public String getMenuItemId() { return menuItemId; }
    public void setMenuItemId(String menuItemId) { this.menuItemId = menuItemId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public List<String> getCustomizations() { return customizations; }
    public void setCustomizations(List<String> customizations) { this.customizations = customizations; }
    public Map<String, Object> getNutrition() { return nutrition; }
    public void setNutrition(Map<String, Object> nutrition) { this.nutrition = nutrition; }
    public String getDietaryTarget() { return dietaryTarget; }
    public void setDietaryTarget(String dietaryTarget) { this.dietaryTarget = dietaryTarget; }
    public String getSpecialInstructions() { return specialInstructions; }
    public void setSpecialInstructions(String specialInstructions) { this.specialInstructions = specialInstructions; }
    public double getAddOnPrice() { return addOnPrice; }
    public void setAddOnPrice(double addOnPrice) { this.addOnPrice = addOnPrice; }
}
