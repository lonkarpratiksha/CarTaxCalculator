package com.cartaxsystem.carpricing.component;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.cartaxsystem.carpricing.model.Region;
import com.cartaxsystem.carpricing.strategy.RegionR1TaxStrategy;
import com.cartaxsystem.carpricing.strategy.RegionR2TaxStrategy;
import com.cartaxsystem.carpricing.strategy.RegionR3TaxStrategy;
import com.cartaxsystem.carpricing.strategy.RegionR4TaxStrategy;
import com.cartaxsystem.carpricing.strategy.TaxCalculationStrategy;

@Component 
public class StrategyResolver {
    Map<Region, TaxCalculationStrategy> strategies;

    public StrategyResolver(
            RegionR1TaxStrategy r1,
            RegionR2TaxStrategy r2,
            RegionR3TaxStrategy r3,
            RegionR4TaxStrategy r4) {

        strategies = new HashMap<>();

        strategies.put(Region.R1, r1);
        strategies.put(Region.R2, r2);
        strategies.put(Region.R3, r3);
        strategies.put(Region.R4, r4);
    }

    public TaxCalculationStrategy getStrategy(Region region) {
        TaxCalculationStrategy strategy= strategies.get(region);
        return strategy;
    }

    
    
}
