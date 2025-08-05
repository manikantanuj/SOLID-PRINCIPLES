package com.solid;

import java.util.ArrayList;
import java.util.List;

public class ProductCart {
    private List<Product> productsList = new ArrayList<>();

    public List<Product> getProducts() {
        return this.productsList;
    }

    public List<Product> removeProduct(Product product){
         this.productsList.remove(product);
         return productsList;
    }

    public void addProductsToCart(Product product) {
        this.productsList.add(product);
    }

    public List<Product> getProductsList() {
        return productsList;
    }

    public void setProductsList(List<Product> productsList) {
        this.productsList = productsList;
    }

    public ProductCart(List<Product> productsList) {
        this.productsList = productsList;
    }

     public ProductCart() {
        //TODO Auto-generated constructor stub
    }

     public double calculateTotal() {
        double total = 0;
        for (Product p : productsList) {
            total += p.getPrice();
        }
        return total;
    }
    

    

}
