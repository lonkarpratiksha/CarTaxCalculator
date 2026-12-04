package com.cartaxsystem.carpricing.component;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.cartaxsystem.carpricing.model.Region;

@Deprecated 
@Component
public class CountryRegionResolver {
    private final Map<String, Region> countryRegions = Map.ofEntries(
        Map.entry("united states", Region.R1), 
        Map.entry("usa", Region.R1),
        Map.entry("canada", Region.R1), 
        Map.entry("mexico", Region.R1),
        Map.entry("united kingdom", Region.R2), 
        Map.entry("uk", Region.R2),
        Map.entry("france", Region.R2), 
        Map.entry("germany", Region.R2),
        Map.entry("italy", Region.R2), 
        Map.entry("spain", Region.R2),
        Map.entry("india", Region.R3), 
        Map.entry("china", Region.R3),
        Map.entry("japan", Region.R3), 
        Map.entry("singapore", Region.R3),
        Map.entry("south korea", Region.R3), 
        Map.entry("thailand", Region.R3),
        Map.entry("africa", Region.R4), 
        Map.entry("south africa", Region.R4),
        Map.entry("nigeria", Region.R4), 
        Map.entry("kenya", Region.R4),
        Map.entry("egypt", Region.R4), 
        Map.entry("ghana", Region.R4)
    );

    public Region getRegion(String country){
        Region region;
        if(country!= null){
            region =countryRegions.get(country.trim().toLowerCase());
        }else{
            throw new IllegalArgumentException("Unsupported country: " + country);
 
        }
        return region;

    }
}
