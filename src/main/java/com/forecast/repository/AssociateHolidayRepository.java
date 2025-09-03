package com.forecast.repository;

import com.forecast.entity.AssociateHoliday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface AssociateHolidayRepository extends JpaRepository<AssociateHoliday, Long> {
    
    @Modifying
    @Transactional
    @Query("DELETE FROM AssociateHoliday a WHERE a.uploadYear = :year AND a.uploadMonth = :month")
    void deleteByYearAndMonth(Integer year, Integer month);
    
    long countByUploadYearAndUploadMonth(Integer year, Integer month);
}