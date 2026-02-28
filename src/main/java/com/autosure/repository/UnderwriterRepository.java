package com.autosure.repository;

import com.autosure.entity.Insurance;
import com.autosure.entity.Underwriter;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UnderwriterRepository extends JpaRepository<Underwriter, Long> {
    // findById(Long id) is already provided by JpaRepository — don't redeclare it
    List<Insurance> findByUnderwriterId(Long underwriterId);
}