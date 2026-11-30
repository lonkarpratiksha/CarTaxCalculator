package com.cartaxsystem.carpricing.strategy;

import com.cartaxsystem.carpricing.model.Region;

public interface TaxCalculationStrategy {
    
    Region region();
    double calculateTax(double basePrice, double taxRate);

}
