package com.kanombe.hospital_management_system.repository;



import com.kanombe.hospital_management_system.entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface HospitalRepository extends JpaRepository<Hospital, Long> {
    boolean existsByName(String name);
    Optional<Hospital> findByName(String name);
}