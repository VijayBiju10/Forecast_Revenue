package com.forecast.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ExcelReaderUtil {
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    public static List<List<Object>> readExcelFile(MultipartFile file) throws IOException {
        List<List<Object>> data = new ArrayList<>();
        
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Skip header row
                
                List<Object> rowData = new ArrayList<>();
                for (Cell cell : row) {
                    Object cellValue = getCellValue(cell);
                    rowData.add(cellValue);
                }
                
                if (!isEmptyRow(rowData)) {
                    data.add(rowData);
                }
            }
        }
        
        return data;
    }
    
    private static Object getCellValue(Cell cell) {
        if (cell == null) return null;
        
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> {
                if (DateUtil.isCellDateFormatted(cell)) {
                    yield cell.getLocalDateTimeCellValue().toLocalDate();
                } else {
                    double numericValue = cell.getNumericCellValue();
                    if (numericValue == (long) numericValue) {
                        yield (long) numericValue;
                    } else {
                        yield BigDecimal.valueOf(numericValue);
                    }
                }
            }
            case BOOLEAN -> cell.getBooleanCellValue();
            case FORMULA -> {
                FormulaEvaluator evaluator = cell.getSheet().getWorkbook().getCreationHelper().createFormulaEvaluator();
                CellValue cellValue = evaluator.evaluate(cell);
                yield switch (cellValue.getCellType()) {
                    case STRING -> cellValue.getStringValue();
                    case NUMERIC -> {
                        double numericValue = cellValue.getNumberValue();
                        if (numericValue == (long) numericValue) {
                            yield (long) numericValue;
                        } else {
                            yield BigDecimal.valueOf(numericValue);
                        }
                    }
                    case BOOLEAN -> cellValue.getBooleanValue();
                    default -> null;
                };
            }
            default -> null;
        };
    }
    
    private static boolean isEmptyRow(List<Object> rowData) {
        return rowData.stream().allMatch(cell -> cell == null || cell.toString().trim().isEmpty());
    }
    
    public static Long safeLongValue(Object value) {
        if (value == null) return null;
        if (value instanceof Long) return (Long) value;
        if (value instanceof Number) return ((Number) value).longValue();
        if (value instanceof String) {
            try {
                return Long.parseLong(((String) value).trim());
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
    
    public static Integer safeIntegerValue(Object value) {
        if (value == null) return null;
        if (value instanceof Integer) return (Integer) value;
        if (value instanceof Number) return ((Number) value).intValue();
        if (value instanceof String) {
            try {
                return Integer.parseInt(((String) value).trim());
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
    
    public static BigDecimal safeBigDecimalValue(Object value) {
        if (value == null) return null;
        if (value instanceof BigDecimal) return (BigDecimal) value;
        if (value instanceof Number) return BigDecimal.valueOf(((Number) value).doubleValue());
        if (value instanceof String) {
            try {
                return new BigDecimal(((String) value).trim());
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
    
    public static String safeStringValue(Object value) {
        return value != null ? value.toString().trim() : null;
    }
    
    public static LocalDate safeDateValue(Object value) {
        if (value == null) return null;
        if (value instanceof LocalDate) return (LocalDate) value;
        if (value instanceof String) {
            try {
                return LocalDate.parse(((String) value).trim(), DATE_FORMATTER);
            } catch (Exception e) {
                return null;
            }
        }
        return null;
    }
}