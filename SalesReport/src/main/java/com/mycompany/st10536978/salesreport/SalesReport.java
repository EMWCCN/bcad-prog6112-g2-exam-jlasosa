/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.st10536978.salesreport;

import java.util.Scanner;

/**
 *
 * @author HP.VICTUS
 */
public class SalesReport {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] brand = {
            "COZY Nights Monarch mattress",
            "Restoric Barbatos mattress",
            "Sealy phuket mattress"
        };

        String[] month = {
            "month 1",
            "month 2",
            "month 3"
        };

        int[][] sales = new int[3][3];

        System.out.println();


        for (int row = 0; row < brand.length; row++) {

            for (int col = 0; col < month.length; col++) {

                System.out.print(
                    "Enter the number of sales for "
                    + month[col]
                    + " for "
                    + brand[row]
                    + ": "
                );

                sales[row][col] = input.nextInt();
            }
        }
        

        int[] Totals = new int[brand.length];


        

        for (int row = 0; row < sales.length; row++) {

            for (int col = 0; col < sales[row].length; col++) {

                Totals[row] += sales[row][col];
            }
        }


        

        int highestIndex = 0;

        for (int i = 1; i < Totals.length; i++) {

            if (Totals[i] > Totals[highestIndex]) {

                highestIndex = i;
            }
        }


        

        System.out.println();
        System.out.println("PRODUCT SALES REPORT");
        System.out.println();


        

        System.out.println("TOTAL PRODUCT SALES");
        System.out.println();


        for (int i = 0; i < brand.length; i++) {

            System.out.println(
                brand[i] + "\t\t" + Totals[i]
            );
        }
        int av = 0;
    int count = 0;

    for (int row = 0; row < sales.length; row++) {

        for (int col = 0; col < sales[row].length; col++) {
            av += sales[row][col];
            count++;
        }
    }

    double average = (double) av / count;

    System.out.println("AVERAGE PRODUCT SALES: " + average);
    
        int total = 0;

    for (int row = 0; row < sales.length; row++) {

        for (int col = 0; col < sales[row].length; col++) {
            total += sales[row][col];
        }
    }

    System.out.println("TOTAL: " + total);


        System.out.println();

        System.out.println(
            "MOST POPULAR PRODUCT: "
            + brand[highestIndex]
        );
        
    }
    
    
    
    
}
