/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.st10536978.mattresssales;

/**
 *
 * @author HP.VICTUS
 */
public class ProductCalculations implements IProductCalculations {
    public static final double VAT = 0.15;
    public static final double commision = 0.05;

    private final double Price;

    public ProductCalculations(double productPrice) {
        this.Price = productPrice;
    }

    public double getProductPrice() {
        return Price;
    }

    
    @Override
    public double GetVat() {
        return (Price * VAT);
    }

   
    @Override
    public double GetCommission() {
        return (Price * commision);
    }

    
    @Override
    public double GetTotal() {
        return (Price + GetVat() + GetCommission());
    }

}
