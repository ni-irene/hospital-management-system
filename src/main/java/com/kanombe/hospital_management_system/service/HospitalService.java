package com.kanombe.hospital_management_system.service;


import com.kanombe.hospital_management_system.DTO.HospitalRegistrationRequest;
import com.kanombe.hospital_management_system.DTO.HospitalRegistrationResponse;

public interface HospitalService {
    HospitalRegistrationResponse registerHospital(HospitalRegistrationRequest request);
}