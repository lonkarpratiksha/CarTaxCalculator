package com.cartaxsystem.carpricing.exception;

import java.io.IOException;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.opencsv.exceptions.CsvValidationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<String> handleException(
                        IllegalArgumentException ex) {

                return ResponseEntity.badRequest()
                                .body(ex.getMessage());
        }

        @ExceptionHandler(IOException.class)
        public ResponseEntity<String> handleIOException(
                        IOException ex) {

                return ResponseEntity
                                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body( "Unable to read CSV file");
        }

        @ExceptionHandler (CsvValidationException.class)
        public ResponseEntity<String> handleCsvValidationException(
                CsvValidationException ex){
                
                return ResponseEntity
                        .status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(ex.getMessage());

        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<String> handleGeneralException(
                        Exception ex) {

                return ResponseEntity
                                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body("Something went wrong");
        }
        


        
}
