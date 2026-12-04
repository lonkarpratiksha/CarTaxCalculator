package com.cartaxsystem.carpricing.model;

import java.util.List;

public enum  Region {
    //R1, R2, R3, R4
    R1("united states", "usa", "canada", "mexico"),

    R2("united kingdom", "uk", "france", "germany",
       "italy", "spain"),

    R3("india", "china", "japan", "singapore",
       "south korea", "thailand"),

    R4("africa", "south africa", "nigeria",
       "kenya", "egypt", "ghana");

    List<String> countries;

    Region(String...countries) {
        this.countries= List.of(countries);
    }

    public List<String> getcountries(){
        return countries;
    }
    


    public static Region getRegion(String country){
        String countryName= country.trim().toLowerCase();

        for(Region r : Region.values()){
            if(r.countries.contains(countryName)){
                return r;
            }
        }    
        throw new IllegalArgumentException("Country does not exist: " + countryName);
    }
    
}
