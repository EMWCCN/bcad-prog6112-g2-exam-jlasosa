/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.st10536978.salesreport;

/**
 *
 * @author HP.VICTUS
 */
public class Product implements IProduct  {
    
    
    private final String[] productNames;
    private final int[][] sales;

    public Product(String[] productNames, int[][] sales) {
        this.productNames = productNames;
        this.sales = sales;
    }

    @Override
    public int GetTotalProductsSold() {
        int total = 0;
        for (int[] productSales : sales) {
            for (int sale : productSales) {
                total += sale;
            }
        }
        return total;
    }

    /**
     * Average number of products sold per entry (each product for each month).
     * For the sample data: 153 / 9 = 17.
     */
    @Override
    public double GetAverageProductSold() {
        int entries = 0;
        for (int[] productSales : sales) {
            entries += productSales.length;
        }
        return entries == 0 ? 0 : (double) GetTotalProductsSold() / entries;
    }

    
    @Override
    public String GetMostPopularProduct() {
        return productNames[getMostPopularIndex()];
    }

    
    public int getProductTotal(int productIndex) {
        int total = 0;
        for (int sale : sales[productIndex]) {
            total += sale;
        }
        return total;
    }

    
    public int getMostPopularBestMonth() {
        int best = 0;
        for (int sale : sales[getMostPopularIndex()]) {
            if (sale > best) {
                best = sale;
            }
        }
        return best;
    }

    private int getMostPopularIndex() {
        int topIndex = 0;
        for (int i = 1; i < productNames.length; i++) {
            if (getProductTotal(i) > getProductTotal(topIndex)) {
                topIndex = i;
            }
        }
        return topIndex;
    }

    
    
    
    
    
    
    
    
    
}
