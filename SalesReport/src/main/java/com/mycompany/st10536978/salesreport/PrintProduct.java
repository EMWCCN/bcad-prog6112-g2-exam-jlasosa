/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.st10536978.salesreport;

/**
 *
 * @author HP.VICTUS
 */
public class PrintProduct extends Product {
    
    private final Product product;

    public PrintProduct(String[] productNames, int[][] sales) {
        super(productNames, sales);
    }
    public void printTotalSales() {
        System.out.println("TOTAL PRODUCT SALs: " + product.GetTotalProductsSold());
    }

    public void printAverageSales() {
        System.out.println("AVERAGE PRODUCT SALES: " + Math.round(product.GetAverageProductSold()));
    }

    public void printMostPopularProduct() {
        System.out.println("MOST POPULAR PRODUCT: " + product.GetMostPopularProduct());
    }

    public void printReport() {
        printTotalSales();
        printAverageSales();
        printMostPopularProduct();
    }
    
    
    
    
    
    
}
