package com.forecast.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "most_likely_sheet")
public class MostLikelySheet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "associate_id")
    private Long associateId;

    @Column(name = "associate_name")
    private String associateName;

    @Column(name = "project_id")
    private String projectId;

    @Column(name = "project_description")
    private String projectDescription;

    @Column(name = "project_billability")
    private String projectBillability;

//    @Column(name = "project_manager_id")
//    private String projectManagerId;

    @Column(name = "project_manager_name")
    private String projectManagerName;

    @Column(name = "grade")
    private String grade;

    @Column(name = "sl")
    private String sl;

    @Column(name = "billability_status")
    private String billabilityStatus;

    @Column(name = "country")
    private String country;

    @Column(name = "city")
    private String city;

    @Column(name = "percent_allocation")
    private BigDecimal percentAllocation;

    @Column(name = "bill_rate")
    private BigDecimal billRate;

    @Column(name = "current_start_date")
    private LocalDate currentStartDate;

    @Column(name = "current_end_date")
    private LocalDate currentEndDate;

    @Column(name = "upload_year")
    private Integer uploadYear;

    @Column(name = "upload_month")
    private Integer uploadMonth;

    // Default constructor
    public MostLikelySheet() {}

    // Getters and Setters (same as BaselineSheet)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getAssociateId() { return associateId; }
    public void setAssociateId(Long associateId) { this.associateId = associateId; }

    public String getAssociateName() { return associateName; }
    public void setAssociateName(String associateName) { this.associateName = associateName; }

    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }

    public String getProjectDescription() { return projectDescription; }
    public void setProjectDescription(String projectDescription) { this.projectDescription = projectDescription; }

    public String getProjectBillability() { return projectBillability; }
    public void setProjectBillability(String projectBillability) { this.projectBillability = projectBillability; }
//
//    public String getProjectManagerId() { return projectManagerId; }
//    public void setProjectManagerId(String projectManagerId) { this.projectManagerId = projectManagerId; }

    public String getProjectManagerName() { return projectManagerName; }
    public void setProjectManagerName(String projectManagerName) { this.projectManagerName = projectManagerName; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getSl() { return sl; }
    public void setSl(String sl) { this.sl = sl; }

    public String getBillabilityStatus() { return billabilityStatus; }
    public void setBillabilityStatus(String billabilityStatus) { this.billabilityStatus = billabilityStatus; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public BigDecimal getPercentAllocation() { return percentAllocation; }
    public void setPercentAllocation(BigDecimal percentAllocation) { this.percentAllocation = percentAllocation; }

    public BigDecimal getBillRate() { return billRate; }
    public void setBillRate(BigDecimal billRate) { this.billRate = billRate; }

    public LocalDate getCurrentStartDate() { return currentStartDate; }
    public void setCurrentStartDate(LocalDate currentStartDate) { this.currentStartDate = currentStartDate; }

    public LocalDate getCurrentEndDate() { return currentEndDate; }
    public void setCurrentEndDate(LocalDate currentEndDate) { this.currentEndDate = currentEndDate; }

    public Integer getUploadYear() { return uploadYear; }
    public void setUploadYear(Integer uploadYear) { this.uploadYear = uploadYear; }

    public Integer getUploadMonth() { return uploadMonth; }
    public void setUploadMonth(Integer uploadMonth) { this.uploadMonth = uploadMonth; }
}