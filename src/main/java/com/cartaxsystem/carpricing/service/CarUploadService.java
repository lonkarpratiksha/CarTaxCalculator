package com.cartaxsystem.carpricing.service;

import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cartaxsystem.carpricing.component.CountryRegionResolver;
import com.cartaxsystem.carpricing.component.StrategyResolver;
import com.cartaxsystem.carpricing.dto.CarPriceResult;
import com.cartaxsystem.carpricing.dto.UploadResponse;
import com.cartaxsystem.carpricing.model.Region;
import com.cartaxsystem.carpricing.strategy.TaxCalculationStrategy;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

@Service 
public class CarUploadService {
    
    CountryRegionResolver countryRegionResolver;
    StrategyResolver strategyResolver;


    public UploadResponse process(MultipartFile file) throws IOException,CsvValidationException{
        //checks if file is null or not
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        //checks file type is csv or not
        String filename= file.getOriginalFilename();
        if(filename==null || !filename.toLowerCase().endsWith(".csv")){
            throw new IllegalArgumentException(" File type is not .csv, please upload file again");
        }


        List<CarPriceResult> results= new ArrayList();
        int totalRecords=0;
        
        //can throw IOexception
        try(CSVReader reader = new CSVReader(new InputStreamReader(file.getInputStream()))){

            //skips header by skipping first row
            //can throw CsvValidationException
            reader.readNext();

            String[] row;
            while((row=reader.readNext())!=null){

                totalRecords++;

                int carId=Integer.parseInt(row[0]);
                String model= row[1];
                String country= row[2];
                double basePrice= Double.parseDouble(row[3]);
                double taxRate= Double.parseDouble(row[3]);

                //not in use
                //@Deprecated 
                //Region region= countryRegionResolver.getRegion(country);

                Region region= Region.getRegion(country);
                TaxCalculationStrategy strategy= strategyResolver.getStrategy(region);
                double taxAmount = strategy.calculateTax(basePrice, taxRate);
                double finalPrice = basePrice + taxAmount;
                
                CarPriceResult carPriceResult = new CarPriceResult(
                    carId, 
                    model, 
                    country, 
                    region,
                    basePrice, 
                    taxRate,
                    taxAmount, 
                    finalPrice
                );
                
                results.add(carPriceResult);
            }
        } catch (IllegalArgumentException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new IllegalArgumentException("Unable to read CSV: " + ex.getMessage(), ex);
        }

        return  new UploadResponse(totalRecords,results);
    }
    

}
