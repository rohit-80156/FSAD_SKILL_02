package com.retail.main;

import com.retail.dao.ProductDAO;
import com.retail.entity.Product;
import com.retail.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        System.out.println("=== INSERT PRODUCTS ===");
        dao.addProduct(new Product("Laptop",     "Dell Inspiron 15",        75000.00, 10));
        dao.addProduct(new Product("Smartphone", "Samsung Galaxy S24",      55000.00, 25));
        dao.addProduct(new Product("Headphones", "Sony WH-1000XM5",        18000.00, 50));
        dao.addProduct(new Product("Keyboard",   "Mechanical RGB Keyboard",  3500.00, 100));
        dao.addProduct(new Product("Mouse",      "Logitech MX Master 3",    6500.00, 75));

        System.out.println("\n=== READ PRODUCT (ID=2) ===");
        dao.getProductById(2);

        System.out.println("\n=== UPDATE PRICE (ID=1) ===");
        dao.updatePrice(1, 68999.00);

        System.out.println("\n=== UPDATE QUANTITY (ID=3) ===");
        dao.updateQuantity(3, 35);

        System.out.println("\n=== READ AFTER UPDATE (ID=1) ===");
        dao.getProductById(1);

        System.out.println("\n=== DELETE PRODUCT (ID=4) ===");
        dao.deleteProduct(4);

        System.out.println("\n=== READ DELETED PRODUCT (ID=4) ===");
        dao.getProductById(4);

        HibernateUtil.shutdown();
        System.out.println("\nDone. SessionFactory closed.");
    }
}