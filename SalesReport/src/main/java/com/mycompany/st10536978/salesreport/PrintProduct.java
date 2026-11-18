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
    
    public static void displayTotal(int[][]sales){
        int total = 0;
        
    for (int row = 0; row < sales.length; row++) {
     
    for (int col = 0; col < sales[row].length; col++) {
        total += sales[row][col];
        
        
    }
    
}
        System.out.println("TOTAL PRODUCT SALES" + total);
    }
    
    
    public static void displayMax(int[][]deliveries ){
      
         int max = deliveries[0][0];

        for (int i = 0; i < deliveries.length; i++) {
        for (int j = 0; j < deliveries[i].length; j++) {

            if (deliveries[i][j] > max) {
                max = deliveries[i][j];
            }
        }
    }

    System.out.println("Maximum Deliveries : " + max);
    }
    
    
    
    
    
    
}
