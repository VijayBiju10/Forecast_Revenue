package com.forecast.dto;

import org.springframework.web.multipart.MultipartFile;

public class UploadRequest {
    private MultipartFile file;
    private String sheetType;
    private Integer year;
    private Integer month;

    public UploadRequest() {}

    public MultipartFile getFile() { return file; }
    public void setFile(MultipartFile file) { this.file = file; }

    public String getSheetType() { return sheetType; }
    public void setSheetType(String sheetType) { this.sheetType = sheetType; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Integer getMonth() { return month; }
    public void setMonth(Integer month) { this.month = month; }
}