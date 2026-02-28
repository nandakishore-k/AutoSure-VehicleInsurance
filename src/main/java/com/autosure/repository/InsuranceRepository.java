package com.autosure.repository;

import com.autosure.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {

    List<Insurance> findByUnderWriterId(Long underWriterId);
    //List<Insurance> findByUnderwriterId(Long underwriterId);

}