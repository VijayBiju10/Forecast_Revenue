package com.forecast.exception;

import com.forecast.dto.UploadResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<UploadResponse> handleMaxUploadSizeExceededException(MaxUploadSizeExceededException e) {
        logger.error("File size exceeded", e);
        UploadResponse response = new UploadResponse(false, "File size exceeded maximum limit of 50MB", 0, null, null, null);
        return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE).body(response);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<UploadResponse> handleGenericException(Exception e) {
        logger.error("Unexpected error occurred", e);
        UploadResponse response = new UploadResponse(false, "An unexpected error occurred: " + e.getMessage(), 0, null, null, null);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}