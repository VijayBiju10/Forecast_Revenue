package com.forecast.repository;

import com.forecast.entity.CognizantHoliday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface CognizantHolidayRepository extends JpaRepository<CognizantHoliday, Long> {
    
    @Modifying
    @Transactional
    @Query("DELETE FROM CognizantHoliday c WHERE c.uploadYear = :year")
    void deleteByYear(Integer year);
    
    long countByUploadYear(Integer year);
}