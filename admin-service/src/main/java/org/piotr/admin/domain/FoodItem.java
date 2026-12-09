package org.piotr.admin.domain;

public class FoodItem {
    private final String foodId;
    private String foodName;
    private String restaurantName;
    private float price;

    public FoodItem(String productId, String foodName ,String restaurantName, float price){
        if(productId == null || productId.isBlank() || productId.length() > 80){
            throw new IllegalArgumentException("FoodItem: Incorrect product Id");
        }
        if(foodName == null || foodName.isBlank() || foodName.length() > 80){
            throw new IllegalArgumentException("FoodItem: Invalid foodName");
        }
        if(restaurantName == null || restaurantName.isBlank() || restaurantName.length() > 80){
            throw new IllegalArgumentException("FoodItem: Invalid restaurantName");
        }
        this.foodId = productId;
        this.foodName = foodName;
        this.restaurantName = restaurantName;
        this.price = price;
    }

    public String get_foodID(){
        return this.foodId;
    }

    public String get_foodName(){
        return this.foodName;
    }

    public void set_foodName(String new_name){
        if(new_name == null || new_name.isBlank() || new_name.length() > 80){
            throw new IllegalArgumentException("FoodItem: Invalid foodName");
        }
    }

    public void set_price(float  new_price){
        if(new_price <= 0){
            throw new IllegalArgumentException("FoodItem: New price must be > 0");
        }
        this.price = new_price;
    }
}
