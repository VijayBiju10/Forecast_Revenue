package com.forecast.controller;

import com.forecast.dto.UploadResponse;
import com.forecast.service.ExcelProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/excel")
@CrossOrigin(origins = "*")
public class ExcelUploadController {
    
    @Autowired
    private ExcelProcessingService excelProcessingService;
    
    @PostMapping("/upload")
    public ResponseEntity<UploadResponse> uploadExcel(
            @RequestParam("file") MultipartFile file,
            @RequestParam("sheetType") String sheetType,
            @RequestParam("year") Integer year,
            @RequestParam(value = "month", required = false) Integer month) {
        
        // Validate file
        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(new UploadResponse(false, "File is empty", 0, sheetType, year, month));
        }
        
        // Validate file extension
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !originalFilename.toLowerCase().endsWith(".xlsx")) {
            return ResponseEntity.badRequest()
                    .body(new UploadResponse(false, "Only .xlsx files are supported", 0, sheetType, year, month));
        }
        
        // Validate sheet type
        String lowerSheetType = sheetType.toLowerCase();
        if (!lowerSheetType.matches("baseline|mostlikely|cognizantholiday|associateholiday")) {
            return ResponseEntity.badRequest()
                    .body(new UploadResponse(false, "Invalid sheet type. Supported types: baseline, mostlikely, cognizantholiday, associateholiday", 0, sheetType, year, month));
        }
        
        // Validate month requirement for certain sheet types
        if ((lowerSheetType.equals("baseline") || lowerSheetType.equals("mostlikely") || lowerSheetType.equals("associateholiday")) 
            && month == null) {
            return ResponseEntity.badRequest()
                    .body(new UploadResponse(false, "Month is required for " + sheetType + " sheet type", 0, sheetType, year, month));
        }
        
        // Validate month range
        if (month != null && (month < 1 || month > 12)) {
            return ResponseEntity.badRequest()
                    .body(new UploadResponse(false, "Month must be between 1 and 12", 0, sheetType, year, month));
        }
        
        // Process the file
        UploadResponse response = excelProcessingService.processExcelFile(file, sheetType, year, month);
        
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.internalServerError().body(response);
        }
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Excel Upload Service is running");
    }
}