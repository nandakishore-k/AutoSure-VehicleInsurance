package com.autosure.controller;

import com.autosure.dto.ApiResponse;
import com.autosure.entity.Underwriter;
import com.autosure.service.UnderwriterService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/underwriter")
public class UnderwriterController {

    @Autowired
    private UnderwriterService service;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Underwriter>> register(
            @RequestBody Underwriter underwriter) {

        Underwriter saved = service.register(underwriter);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Underwriter Registered Successfully", saved)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Underwriter>> login(
            @RequestBody Underwriter underwriter) {

        Underwriter loggedIn = service.login(
                underwriter.getUnderwriterId(),
                underwriter.getPassword()
        );

        if (loggedIn == null) {
            return ResponseEntity.ok(
                    new ApiResponse<>(false, "Invalid Credentials", null)
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Login Successful", loggedIn)
        );
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<?> searchUnderwriter(@PathVariable Long id) {

        Underwriter underwriter = service.search(id);

        if (underwriter == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Underwriter not found with id: " + id);
        }

        return ResponseEntity.ok(underwriter);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUnderwriter(@PathVariable Long id) {

        boolean deleted = service.delete(id);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Underwriter not found with id: " + id);
        }

        return ResponseEntity.ok("Underwriter deleted successfully");
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllUnderwriters() {

        List<Underwriter> list = service.getAll();

        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No underwriters found");
        }

        return ResponseEntity.ok(list);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUnderwriter(@PathVariable Long id,
                                            @RequestBody Underwriter underwriter) {

        Underwriter updated = service.update(id, underwriter);

        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Underwriter not found with id: " + id);
        }

        return ResponseEntity.ok(updated);
    }
    
    
}