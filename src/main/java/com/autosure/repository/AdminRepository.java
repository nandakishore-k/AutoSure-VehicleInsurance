package com.autosure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.autosure.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Admin findByUsername(String username);
}