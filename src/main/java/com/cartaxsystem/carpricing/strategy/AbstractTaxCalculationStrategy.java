package com.cartaxsystem.carpricing.strategy;

public  abstract  class AbstractTaxCalculationStrategy implements TaxCalculationStrategy {

    @Override
    public double calculateTax(double basePrice, double taxRate) {
        double taxAmount= basePrice * taxRate / 100;
        return taxAmount;
    }
   
}

