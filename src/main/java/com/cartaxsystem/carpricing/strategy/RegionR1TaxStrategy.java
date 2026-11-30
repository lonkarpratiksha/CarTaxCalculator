package com.cartaxsystem.carpricing.strategy;

import com.cartaxsystem.carpricing.model.Region;
import org.springframework.stereotype.Component;

@Component
public class RegionR1TaxStrategy extends  AbstractTaxCalculationStrategy{
    @Override public Region region(){ return Region.R1;}

}

