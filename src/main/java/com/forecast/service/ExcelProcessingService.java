package com.forecast.service;

import com.forecast.dto.UploadResponse;
import com.forecast.entity.*;
import com.forecast.repository.*;
import com.forecast.util.ExcelReaderUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ExcelProcessingService {
    
    private static final Logger logger = LoggerFactory.getLogger(ExcelProcessingService.class);
    
    @Autowired
    private BaselineSheetRepository baselineSheetRepository;
    
    @Autowired
    private MostLikelySheetRepository mostLikelySheetRepository;
    
    @Autowired
    private CognizantHolidayRepository cognizantHolidayRepository;
    
    @Autowired
    private AssociateHolidayRepository associateHolidayRepository;
    
    @Transactional
    public UploadResponse processExcelFile(MultipartFile file, String sheetType, Integer year, Integer month) {
        try {
            List<List<Object>> data = ExcelReaderUtil.readExcelFile(file);
            int recordsProcessed = 0;
            
            switch (sheetType.toLowerCase()) {
                case "baseline":
                    recordsProcessed = processBaselineSheet(data, year, month);
                    break;
                case "mostlikely":
                    recordsProcessed = processMostLikelySheet(data, year, month);
                    break;
                case "cognizantholiday":
                    recordsProcessed = processCognizantHolidaySheet(data, year);
                    break;
                case "associateholiday":
                    recordsProcessed = processAssociateHolidaySheet(data, year, month);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid sheet type: " + sheetType);
            }
            
            return new UploadResponse(true, "File processed successfully", recordsProcessed, sheetType, year, month);
            
        } catch (Exception e) {
            logger.error("Error processing Excel file", e);
            return new UploadResponse(false, "Error processing file: " + e.getMessage(), 0, sheetType, year, month);
        }
    }
    
    private int processBaselineSheet(List<List<Object>> data, Integer year, Integer month) {
        // Delete existing records for the same year and month
        baselineSheetRepository.deleteByYearAndMonth(year, month);
        
        int recordsProcessed = 0;
        for (List<Object> row : data) {
            if (row.size() >= 16) {
                BaselineSheet entity = new BaselineSheet();
                entity.setAssociateId(ExcelReaderUtil.safeLongValue(row.get(0)));
                entity.setAssociateName(ExcelReaderUtil.safeStringValue(row.get(1)));
                entity.setProjectId(ExcelReaderUtil.safeStringValue(row.get(2)));
                entity.setProjectDescription(ExcelReaderUtil.safeStringValue(row.get(3)));
                entity.setProjectBillability(ExcelReaderUtil.safeStringValue(row.get(4)));
                entity.setProjectManagerId(ExcelReaderUtil.safeStringValue(row.get(5)));
                entity.setProjectManagerName(ExcelReaderUtil.safeStringValue(row.get(6)));
                entity.setGrade(ExcelReaderUtil.safeStringValue(row.get(7)));
                entity.setSl(ExcelReaderUtil.safeStringValue(row.get(8)));
                entity.setBillabilityStatus(ExcelReaderUtil.safeStringValue(row.get(9)));
                entity.setCountry(ExcelReaderUtil.safeStringValue(row.get(10)));
                entity.setCity(ExcelReaderUtil.safeStringValue(row.get(11)));
                entity.setPercentAllocation(ExcelReaderUtil.safeBigDecimalValue(row.get(12)));
                entity.setBillRate(ExcelReaderUtil.safeBigDecimalValue(row.get(13)));
                entity.setCurrentStartDate(ExcelReaderUtil.safeDateValue(row.get(14)));
                entity.setCurrentEndDate(ExcelReaderUtil.safeDateValue(row.get(15)));
                entity.setUploadYear(year);
                entity.setUploadMonth(month);
                
                baselineSheetRepository.save(entity);
                recordsProcessed++;
            }
        }
        
        return recordsProcessed;
    }
    
    private int processMostLikelySheet(List<List<Object>> data, Integer year, Integer month) {
        // Delete existing records for the same year and month
        mostLikelySheetRepository.deleteByYearAndMonth(year, month);
        
        int recordsProcessed = 0;
        for (List<Object> row : data) {
            if (row.size() >= 15) {
                MostLikelySheet entity = new MostLikelySheet();
                entity.setAssociateId(ExcelReaderUtil.safeLongValue(row.get(0)));
                entity.setAssociateName(ExcelReaderUtil.safeStringValue(row.get(1)));
                entity.setProjectId(ExcelReaderUtil.safeStringValue(row.get(2)));
                entity.setProjectDescription(ExcelReaderUtil.safeStringValue(row.get(3)));
                entity.setProjectBillability(ExcelReaderUtil.safeStringValue(row.get(4)));
                entity.setProjectManagerName(ExcelReaderUtil.safeStringValue(row.get(5)));
                entity.setGrade(ExcelReaderUtil.safeStringValue(row.get(6)));
                entity.setSl(ExcelReaderUtil.safeStringValue(row.get(7)));
                entity.setBillabilityStatus(ExcelReaderUtil.safeStringValue(row.get(8)));
                entity.setCountry(ExcelReaderUtil.safeStringValue(row.get(9)));
                entity.setCity(ExcelReaderUtil.safeStringValue(row.get(10)));
                entity.setPercentAllocation(ExcelReaderUtil.safeBigDecimalValue(row.get(11)));
                entity.setBillRate(ExcelReaderUtil.safeBigDecimalValue(row.get(12)));
                entity.setCurrentStartDate(ExcelReaderUtil.safeDateValue(row.get(13)));
                entity.setCurrentEndDate(ExcelReaderUtil.safeDateValue(row.get(14)));
                entity.setUploadYear(year);
                entity.setUploadMonth(month);
                
                mostLikelySheetRepository.save(entity);
                recordsProcessed++;
            }
        }
        
        return recordsProcessed;
    }
    
    private int processCognizantHolidaySheet(List<List<Object>> data, Integer year) {
        // Delete existing records for the same year
        cognizantHolidayRepository.deleteByYear(year);
        
        int recordsProcessed = 0;
        for (List<Object> row : data) {
            if (row.size() >= 14) {
                CognizantHoliday entity = new CognizantHoliday();
                entity.setLocation(ExcelReaderUtil.safeStringValue(row.get(0)));
                entity.setJan(ExcelReaderUtil.safeIntegerValue(row.get(1)));
                entity.setFeb(ExcelReaderUtil.safeIntegerValue(row.get(2)));
                entity.setMar(ExcelReaderUtil.safeIntegerValue(row.get(3)));
                entity.setApr(ExcelReaderUtil.safeIntegerValue(row.get(4)));
                entity.setMay(ExcelReaderUtil.safeIntegerValue(row.get(5)));
                entity.setJun(ExcelReaderUtil.safeIntegerValue(row.get(6)));
                entity.setJul(ExcelReaderUtil.safeIntegerValue(row.get(7)));
                entity.setAug(ExcelReaderUtil.safeIntegerValue(row.get(8)));
                entity.setSep(ExcelReaderUtil.safeIntegerValue(row.get(9)));
                entity.setOct(ExcelReaderUtil.safeIntegerValue(row.get(10)));
                entity.setNov(ExcelReaderUtil.safeIntegerValue(row.get(11)));
                entity.setDec(ExcelReaderUtil.safeIntegerValue(row.get(12)));
                entity.setTotal(ExcelReaderUtil.safeIntegerValue(row.get(13)));
                entity.setUploadYear(year);
                
                cognizantHolidayRepository.save(entity);
                recordsProcessed++;
            }
        }
        
        return recordsProcessed;
    }
    
    private int processAssociateHolidaySheet(List<List<Object>> data, Integer year, Integer month) {
        // Delete existing records for the same year and month
        associateHolidayRepository.deleteByYearAndMonth(year, month);
        
        int recordsProcessed = 0;
        for (List<Object> row : data) {
            if (row.size() >= 14) {
                AssociateHoliday entity = new AssociateHoliday();
                entity.setAssociateId(ExcelReaderUtil.safeLongValue(row.get(0)));
                entity.setAssociateName(ExcelReaderUtil.safeStringValue(row.get(1)));
                entity.setJan(ExcelReaderUtil.safeIntegerValue(row.get(2)));
                entity.setFeb(ExcelReaderUtil.safeIntegerValue(row.get(3)));
                entity.setMar(ExcelReaderUtil.safeIntegerValue(row.get(4)));
                entity.setApr(ExcelReaderUtil.safeIntegerValue(row.get(5)));
                entity.setMay(ExcelReaderUtil.safeIntegerValue(row.get(6)));
                entity.setJun(ExcelReaderUtil.safeIntegerValue(row.get(7)));
                entity.setJul(ExcelReaderUtil.safeIntegerValue(row.get(8)));
                entity.setAug(ExcelReaderUtil.safeIntegerValue(row.get(9)));
                entity.setSep(ExcelReaderUtil.safeIntegerValue(row.get(10)));
                entity.setOct(ExcelReaderUtil.safeIntegerValue(row.get(11)));
                entity.setNov(ExcelReaderUtil.safeIntegerValue(row.get(12)));
                entity.setDec(ExcelReaderUtil.safeIntegerValue(row.get(13)));
                entity.setUploadYear(year);
                entity.setUploadMonth(month);
                
                associateHolidayRepository.save(entity);
                recordsProcessed++;
            }
        }
        
        return recordsProcessed;
    }
}