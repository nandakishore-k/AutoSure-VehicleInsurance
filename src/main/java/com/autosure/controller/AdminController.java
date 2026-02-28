package com.autosure.controller;

import com.autosure.dto.ApiResponse;
import com.autosure.entity.Admin;
import com.autosure.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private AdminService service;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Admin>> register(@RequestBody Admin admin) {

        Admin savedAdmin = service.register(admin);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Admin Registered Successfully", savedAdmin)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Admin>> login(@RequestBody Admin admin) {

        Admin loggedInAdmin = service.login(
                admin.getUsername(),
                admin.getPassword()
        );

        if (loggedInAdmin == null) {
            return ResponseEntity.ok(
                    new ApiResponse<>(false, "Invalid Credentials", null)
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Login Successful", loggedInAdmin)
        );
    }
}