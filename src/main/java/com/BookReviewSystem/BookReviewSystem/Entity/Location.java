package com.BookReviewSystem.BookReviewSystem.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "location")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String village;

    @Column(nullable = false)
    private String cell;

    @Column(nullable = false)
    private String sector;

    @Column(nullable = false)
    private String district;

    @Column(nullable = false)
    private String province;

    @Column(nullable = false)
    private String provinceCode;

    public Location() {}

    public Long getId() { return id; }
    public String getVillage() { return village; }
    public String getCell() { return cell; }
    public String getSector() { return sector; }
    public String getDistrict() { return district; }
    public String getProvince() { return province; }
    public String getProvinceCode() { return provinceCode; }

    public void setId(Long id) { this.id = id; }
    public void setVillage(String village) { this.village = village; }
    public void setCell(String cell) { this.cell = cell; }
    public void setSector(String sector) { this.sector = sector; }
    public void setDistrict(String district) { this.district = district; }
    public void setProvince(String province) { this.province = province; }
    public void setProvinceCode(String provinceCode) { this.provinceCode = provinceCode; }
}