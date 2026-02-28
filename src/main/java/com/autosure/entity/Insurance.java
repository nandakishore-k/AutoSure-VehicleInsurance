package com.autosure.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "insurance")
public class Insurance {

    @Id
    private Long policyNo;

    private String vehicleNo;
    private String vehicleType;
    private String customerName;
    private String engineNo;
    private String chassisNo;
    private String phoneNo;
    private String type;
    private Double premiumAmount;

    private double vehicleValue;
    private double ncb;
    private boolean claimStatus;

    private LocalDate fromDate;
    private LocalDate toDate;

    private Long underWriterId;

    public Insurance() {}

    // Getters & Setters

    public Long getPolicyNo() { return policyNo; }
    public void setPolicyNo(Long policyNo) { this.policyNo = policyNo; }

    public String getVehicleNo() { return vehicleNo; }
    public void setVehicleNo(String vehicleNo) { this.vehicleNo = vehicleNo; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getEngineNo() { return engineNo; }
    public void setEngineNo(String engineNo) { this.engineNo = engineNo; }

    public String getChassisNo() { return chassisNo; }
    public void setChassisNo(String chassisNo) { this.chassisNo = chassisNo; }

    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Double getPremiumAmount() { return premiumAmount; }
    public void setPremiumAmount(Double premiumAmount) { this.premiumAmount = premiumAmount; }

    public LocalDate getFromDate() { return fromDate; }
    public void setFromDate(LocalDate fromDate) { this.fromDate = fromDate; }

    public LocalDate getToDate() { return toDate; }
    public void setToDate(LocalDate toDate) { this.toDate = toDate; }

    public Long getUnderWriterId() { return underWriterId; }
    public void setUnderWriterId(Long underWriterId) { this.underWriterId = underWriterId; }

    public double getVehicleValue() {
        return vehicleValue;
    }

    public void setVehicleValue(double vehicleValue) {
        this.vehicleValue = vehicleValue;
    }

    public double getNcb() {
        return ncb;
    }

    public void setNcb(double ncb) {
        this.ncb = ncb;
    }

    public boolean isClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(boolean claimStatus) {
        this.claimStatus = claimStatus;
    }
}