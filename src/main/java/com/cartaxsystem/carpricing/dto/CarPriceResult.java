package com.cartaxsystem.carpricing.dto;

import com.cartaxsystem.carpricing.model.Region;

public record CarPriceResult(
    int carId, 
    String model, 
    String country, 
    Region region,
    double  basePrice, 
    double  taxRate,
    double taxAmount, 
    double finalPrice
) { }
