package com.cartaxsystem.carpricing.dto;

import java.util.*;

public record UploadResponse(int totalRecords, 
                            List<CarPriceResult> results) { }
