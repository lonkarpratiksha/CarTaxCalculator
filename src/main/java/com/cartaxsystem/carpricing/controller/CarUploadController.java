package com.cartaxsystem.carpricing.controller;

import java.io.IOException;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.cartaxsystem.carpricing.dto.UploadResponse;
import com.cartaxsystem.carpricing.service.CarUploadService;
import com.opencsv.exceptions.CsvValidationException;

@RestController
@RequestMapping("/api/cars")
public class CarUploadController {
    CarUploadService carUploadService;

    @PostMapping(value="/upload", consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UploadResponse> upload(@RequestPart("file") MultipartFile file) throws IOException,CsvValidationException{

        return ResponseEntity.ok(carUploadService.process(file));

    }
}
