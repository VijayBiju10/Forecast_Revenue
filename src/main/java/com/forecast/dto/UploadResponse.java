package com.forecast.dto;

public class UploadResponse {
    private boolean success;
    private String message;
    private int recordsProcessed;
    private String sheetType;
    private Integer year;
    private Integer month;

    public UploadResponse() {}

    public UploadResponse(boolean success, String message, int recordsProcessed, String sheetType, Integer year, Integer month) {
        this.success = success;
        this.message = message;
        this.recordsProcessed = recordsProcessed;
        this.sheetType = sheetType;
        this.year = year;
        this.month = month;
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public int getRecordsProcessed() { return recordsProcessed; }
    public void setRecordsProcessed(int recordsProcessed) { this.recordsProcessed = recordsProcessed; }

    public String getSheetType() { return sheetType; }
    public void setSheetType(String sheetType) { this.sheetType = sheetType; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Integer getMonth() { return month; }
    public void setMonth(Integer month) { this.month = month; }
}