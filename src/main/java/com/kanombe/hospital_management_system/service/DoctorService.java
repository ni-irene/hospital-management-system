package com.kanombe.hospital_management_system.service;

import com.kanombe.hospital_management_system.DTO.DoctorRequest;
import com.kanombe.hospital_management_system.DTO.DoctorResponse;

public interface DoctorService {
    DoctorResponse create(DoctorRequest request);
    DoctorResponse getById(Long id, String requesterEmail);
}
