/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.st10536978.salesreport;

/**
 *
 * @author HP.VICTUS
 */
public class Product  {
    
    
    public int GetTotalProductsSold(int[][] sales) {

        int total = 0;

        for (int row = 0; row < sales.length; row++) {
            for (int col = 0; col < sales[row].length; col++) {

                total += sales[row][col];
            }
        }

        return total;
    }

    
    public double GetAverageProductSold(int[][] sales) {

        int total = GetTotalProductsSold(sales);

        return (double) total /
               (sales.length * sales[0].length);
    }

    
    public int GetMostPopularProduct(int[][] sales) {

        int max = sales[0][0];

        for (int[] row : sales) {
            for (int sale : row) {

                if (sale > max) {
                    max = sale;
                }
            }
        }

        return max;
    }

    
    
    
    
    
    
    
    
    
}
