package com.kanombe.hospital_management_system.controller;


import com.kanombe.hospital_management_system.DTO.HospitalRegistrationRequest;
import com.kanombe.hospital_management_system.DTO.HospitalRegistrationResponse;
import com.kanombe.hospital_management_system.service.HospitalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hospitals")
@RequiredArgsConstructor
public class HospitalController {

    private final HospitalService hospitalService;

    @PostMapping("/register")
    public ResponseEntity<HospitalRegistrationResponse> register(
            @Valid @RequestBody HospitalRegistrationRequest request) {
        HospitalRegistrationResponse response = hospitalService.registerHospital(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}