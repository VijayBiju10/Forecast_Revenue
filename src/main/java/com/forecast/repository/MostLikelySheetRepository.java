package com.forecast.repository;

import com.forecast.entity.MostLikelySheet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface MostLikelySheetRepository extends JpaRepository<MostLikelySheet, Long> {
    
    @Modifying
    @Transactional
    @Query("DELETE FROM MostLikelySheet m WHERE m.uploadYear = :year AND m.uploadMonth = :month")
    void deleteByYearAndMonth(Integer year, Integer month);
    
    long countByUploadYearAndUploadMonth(Integer year, Integer month);
}