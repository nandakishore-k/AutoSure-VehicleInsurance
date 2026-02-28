package com.autosure.controller;

import com.autosure.dto.ApiResponse;
import com.autosure.entity.Insurance;
import com.autosure.service.InsuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/insurance")
public class InsuranceController {

    @Autowired
    private InsuranceService service;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<Insurance>> createPolicy(@RequestBody Insurance insurance) {

        Insurance savedPolicy = service.createPolicy(insurance);

        ApiResponse<Insurance> response =
                new ApiResponse<>(true, "Policy Created Successfully", savedPolicy);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Insurance>>> getAllPolicies() {

        List<Insurance> policies = service.getAllPolicies();

        ApiResponse<List<Insurance>> response =
                new ApiResponse<>(true, "All Policies Fetched", policies);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{policyNo}")
    public ResponseEntity<ApiResponse<Insurance>> getPolicy(@PathVariable Long policyNo) {

        Insurance policy = service.getPolicyById(policyNo);

        if (policy == null) {
            return ResponseEntity.ok(
                    new ApiResponse<>(false, "Policy Not Found", null)
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Policy Found", policy)
        );
    }

    // @GetMapping("/underwriter/{id}")
    // public ResponseEntity<ApiResponse<List<Insurance>>> getPoliciesByUnderwriter(@PathVariable Long id) {

    //     List<Insurance> policies = service.getPoliciesByUnderwriter(id);

    //     return ResponseEntity.ok(
    //             new ApiResponse<>(true, "Policies Fetched", policies)
    //     );
    // }
    @GetMapping("/underwriter/{underwriterId}")
    public ResponseEntity<?> getPoliciesByUnderwriter(@PathVariable Long underwriterId) {

        List<Insurance> policies = service.getPoliciesByUnderwriter(underwriterId);

        if (policies.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No policies found for Underwriter ID: " + underwriterId);
        }

        return ResponseEntity.ok(policies);
    }

    @DeleteMapping("/delete/{policyNo}")
    public ResponseEntity<ApiResponse<String>> deletePolicy(@PathVariable Long policyNo) {

        boolean deleted = service.deletePolicy(policyNo);

        if (!deleted) {
            return ResponseEntity.ok(
                    new ApiResponse<>(false, "Policy Not Found", null)
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Policy Deleted Successfully", null)
        );
    }

    @PutMapping("/renew/{policyNo}")
    public ResponseEntity<?> renewPolicy(@PathVariable Long policyNo) {

        Insurance renewed = service.renewPolicy(policyNo);

        if (renewed == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Policy not found with policy number: " + policyNo);
        }

        return ResponseEntity.ok(renewed);
    }

    @PutMapping("/changePolicy/{policyNo}")
    public ResponseEntity<?> changePolicy(@PathVariable Long policyNo) {

        String response = service.changePolicy(policyNo);

        if (response.equals("Policy not found")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        if (response.startsWith("No provision")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        return ResponseEntity.ok(response);
    }
}