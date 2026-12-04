package com.cartaxsystem.carpricing.dto;

import java.util.List;

public record UploadResponse(int totalRecords, 
                            List<CarPriceResult> results) { }
