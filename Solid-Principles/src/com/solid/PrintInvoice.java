package com.solid;

public class PrintInvoice {
private ProductCart productCart;

public PrintInvoice(ProductCart productCart) {
    this.productCart = productCart;
}

public void printInvoice() {
    System.out.println("System Invoice");
    for(Product p : productCart.getProducts()) {
        System.out.println(p.getName() + "- Rs - "+ p.getPrice());
    }
    System.out.println("Total Rs - "+productCart.calculateTotal());
}
}
