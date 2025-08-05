package com.solid;

import java.util.List;

public class SRPMain {

    public static void main(String[] args) {
        ProductCart cart = new ProductCart();
        Product product = new Product("Laptop", 89990);
        cart.addProductsToCart(new Product("MOBILE", 50000));
        cart.addProductsToCart(new Product("Mouse", 2000));
        cart.addProductsToCart(product);

        List<Product> products =cart.removeProduct(product);
        products.forEach(x-> System.out.println(x.getName() + "" + x.getPrice()));

        PrintInvoice printInvoice = new PrintInvoice(cart);
        printInvoice.printInvoice();


        ProductCart cart1 = new ProductCart();
        Product product1 = new Product("Laptop NEW", 8900990);
        cart1.addProductsToCart(new Product("MOBILE NEW", 598800));
        cart1.addProductsToCart(new Product("Mouse NEW", 209900));
        cart1.addProductsToCart(product1);

        PrintInvoice printInvoice1 = new PrintInvoice(cart1);
        printInvoice1.printInvoice();

        CartDbStorage cartDbStorage = new CartDbStorage(cart);
        cartDbStorage.saveToDb();
    }

}
