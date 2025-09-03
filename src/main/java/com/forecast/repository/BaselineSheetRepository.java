package com.forecast.repository;

import com.forecast.entity.BaselineSheet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface BaselineSheetRepository extends JpaRepository<BaselineSheet, Long> {
    
    @Modifying
    @Transactional
    @Query("DELETE FROM BaselineSheet b WHERE b.uploadYear = :year AND b.uploadMonth = :month")
    void deleteByYearAndMonth(Integer year, Integer month);
    
    long countByUploadYearAndUploadMonth(Integer year, Integer month);
}