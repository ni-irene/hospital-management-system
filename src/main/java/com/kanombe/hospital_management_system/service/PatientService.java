package com.kanombe.hospital_management_system.service;

import com.kanombe.hospital_management_system.DTO.PatientRequest;
import com.kanombe.hospital_management_system.DTO.PatientResponse;

public interface PatientService {
    PatientResponse register(PatientRequest request);
    PatientResponse getById(Long id, String requesterEmail);
    PatientResponse update(Long id, PatientRequest request, String requesterEmail);
    PatientResponse patch(Long id, PatientRequest request, String requesterEmail);
    void delete(Long id, String requesterEmail);
}
