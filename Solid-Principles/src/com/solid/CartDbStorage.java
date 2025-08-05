package com.solid;

public class CartDbStorage {

    private ProductCart productCart;

    public CartDbStorage(ProductCart productCart) {
        this.productCart = productCart;
    }

    public void saveToDb() {
        System.out.println("Product Card is saved " +productCart);
    }

}
