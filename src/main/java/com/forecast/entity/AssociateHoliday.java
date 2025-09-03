package com.forecast.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "associate_holiday")
public class AssociateHoliday {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "associate_id")
    private Long associateId;

    @Column(name = "associate_name")
    private String associateName;

    @Column(name = "jan")
    private Integer jan;

    @Column(name = "feb")
    private Integer feb;

    @Column(name = "mar")
    private Integer mar;

    @Column(name = "apr")
    private Integer apr;

    @Column(name = "may")
    private Integer may;

    @Column(name = "jun")
    private Integer jun;

    @Column(name = "jul")
    private Integer jul;

    @Column(name = "aug")
    private Integer aug;

    @Column(name = "sep")
    private Integer sep;

    @Column(name = "oct")
    private Integer oct;

    @Column(name = "nov")
    private Integer nov;

    @Column(name = "dec")
    private Integer dec;

    @Column(name = "upload_year")
    private Integer uploadYear;

    @Column(name = "upload_month")
    private Integer uploadMonth;

    // Default constructor
    public AssociateHoliday() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getAssociateId() { return associateId; }
    public void setAssociateId(Long associateId) { this.associateId = associateId; }

    public String getAssociateName() { return associateName; }
    public void setAssociateName(String associateName) { this.associateName = associateName; }

    public Integer getJan() { return jan; }
    public void setJan(Integer jan) { this.jan = jan; }

    public Integer getFeb() { return feb; }
    public void setFeb(Integer feb) { this.feb = feb; }

    public Integer getMar() { return mar; }
    public void setMar(Integer mar) { this.mar = mar; }

    public Integer getApr() { return apr; }
    public void setApr(Integer apr) { this.apr = apr; }

    public Integer getMay() { return may; }
    public void setMay(Integer may) { this.may = may; }

    public Integer getJun() { return jun; }
    public void setJun(Integer jun) { this.jun = jun; }

    public Integer getJul() { return jul; }
    public void setJul(Integer jul) { this.jul = jul; }

    public Integer getAug() { return aug; }
    public void setAug(Integer aug) { this.aug = aug; }

    public Integer getSep() { return sep; }
    public void setSep(Integer sep) { this.sep = sep; }

    public Integer getOct() { return oct; }
    public void setOct(Integer oct) { this.oct = oct; }

    public Integer getNov() { return nov; }
    public void setNov(Integer nov) { this.nov = nov; }

    public Integer getDec() { return dec; }
    public void setDec(Integer dec) { this.dec = dec; }

    public Integer getUploadYear() { return uploadYear; }
    public void setUploadYear(Integer uploadYear) { this.uploadYear = uploadYear; }

    public Integer getUploadMonth() { return uploadMonth; }
    public void setUploadMonth(Integer uploadMonth) { this.uploadMonth = uploadMonth; }
}