package com.autosure.service;

import com.autosure.entity.Insurance;
import com.autosure.repository.InsuranceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

// @Service
// public class InsuranceService {

//     @Autowired
//     private InsuranceRepository repository;

//    public Insurance createPolicy(Insurance insurance) {
//     return repository.save(insurance);
// }

@Service
public class InsuranceService {

    @Autowired
    private InsuranceRepository repository;

    public Insurance createPolicy(Insurance insurance) {

        double baseAmount = 0;
        double premium = 0;

        String vehicleType = insurance.getVehicleType();
        double vehicleValue = insurance.getVehicleValue();
        double ncb = insurance.getNcb();
        boolean isOldVehicle = insurance.isClaimStatus();

        // 🔹 Base Amount
        if (vehicleType.equalsIgnoreCase("TwoWheeler")) {
            baseAmount = 2500;
            premium = vehicleValue * 0.10;
        } 
        else if (vehicleType.equalsIgnoreCase("FourWheeler")) {
            baseAmount = 4500;
            premium = vehicleValue * 0.15;
        } 
        else {
            throw new RuntimeException("Invalid Vehicle Type");
        }

        // 🔹 If old vehicle → subtract NCB
        if (isOldVehicle) {
            premium = premium - ncb;
            if (premium < 0) {
                premium = 0;
            }
        }

        double totalPremium = baseAmount + premium;
        insurance.setPremiumAmount(totalPremium);

        // 🔹 Auto set policy dates
        LocalDate fromDate = LocalDate.now();
        LocalDate toDate = fromDate.plusDays(365);

        insurance.setFromDate(fromDate);
        insurance.setToDate(toDate);

        return repository.save(insurance);
    }


    public List<Insurance> getAllPolicies() {
        return repository.findAll();
    }

    public Insurance getPolicyById(Long policyNo) {
        return repository.findById(policyNo).orElse(null);
    }

    public List<Insurance> getPoliciesByUnderwriter(Long id) {
        return repository.findByUnderWriterId(id);
    }

    public boolean deletePolicy(Long policyNo) {
        if (!repository.existsById(policyNo)) {
            return false;
        }
        repository.deleteById(policyNo);
        return true;
    }

    public Insurance renewPolicy(Long policyNo) {

        Insurance insurance = repository.findById(policyNo).orElse(null);

        if (insurance == null) {
            return null;
        }

        LocalDate today = LocalDate.now();
        LocalDate existingToDate = insurance.getToDate();

        LocalDate newFromDate;
        LocalDate newToDate;

        // 🔹 Case 1: Expired
        if (existingToDate.isBefore(today)) {

            newFromDate = today;
            newToDate = newFromDate.plusDays(365);

        } 
        // 🔹 Case 2: Not Expired
        else {

            newFromDate = existingToDate;
            newToDate = newFromDate.plusDays(365);
        }

        insurance.setFromDate(newFromDate);
        insurance.setToDate(newToDate);

        return repository.save(insurance);
    }

    public String changePolicy(Long policyNo) {

        Insurance insurance = repository.findById(policyNo).orElse(null);

        if (insurance == null) {
            return "Policy not found";
        }

        String type = insurance.getType();

        if (type.equalsIgnoreCase("ThirdParty")) {
            return "No provision to update policy type from ThirdParty to FullCover";
        }

        if (type.equalsIgnoreCase("FullCover")) {
            insurance.setType("ThirdParty");
            repository.save(insurance);
            return "Policy type successfully changed to ThirdParty";
        }

        return "Invalid policy type";
    }

    

}