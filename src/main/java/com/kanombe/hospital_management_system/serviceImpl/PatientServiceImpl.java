package com.kanombe.hospital_management_system.serviceImpl;

import com.kanombe.hospital_management_system.DTO.PatientRequest;
import com.kanombe.hospital_management_system.DTO.PatientResponse;
import com.kanombe.hospital_management_system.entity.Patient;
import com.kanombe.hospital_management_system.exception.DuplicateResourceException;
import com.kanombe.hospital_management_system.repository.PatientRepository;
import com.kanombe.hospital_management_system.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public PatientResponse register(PatientRequest request) {
        if (patientRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already registered");
        }
        Patient patient = Patient.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phoneNumber(request.getPhoneNumber())
                .dateOfBirth(request.getDateOfBirth())
                .build();
        return toResponse(patientRepository.save(patient));
    }

    @Override
    public PatientResponse getById(Long id, String requesterEmail) {
        Patient patient = findAndVerifyOwnership(id, requesterEmail);
        return toResponse(patient);
    }

    @Override
    @Transactional
    public PatientResponse update(Long id, PatientRequest request, String requesterEmail) {
        Patient patient = findAndVerifyOwnership(id, requesterEmail);
        patient.setFullName(request.getFullName());
        patient.setEmail(request.getEmail());
        patient.setPassword(passwordEncoder.encode(request.getPassword()));
        patient.setPhoneNumber(request.getPhoneNumber());
        patient.setDateOfBirth(request.getDateOfBirth());
        return toResponse(patientRepository.save(patient));
    }

    @Override
    @Transactional
    public PatientResponse patch(Long id, PatientRequest request, String requesterEmail) {
        Patient patient = findAndVerifyOwnership(id, requesterEmail);
        if (request.getFullName() != null) patient.setFullName(request.getFullName());
        if (request.getEmail() != null) patient.setEmail(request.getEmail());
        if (request.getPassword() != null) patient.setPassword(passwordEncoder.encode(request.getPassword()));
        if (request.getPhoneNumber() != null) patient.setPhoneNumber(request.getPhoneNumber());
        if (request.getDateOfBirth() != null) patient.setDateOfBirth(request.getDateOfBirth());
        return toResponse(patientRepository.save(patient));
    }

    @Override
    @Transactional
    public void delete(Long id, String requesterEmail) {
        Patient patient = findAndVerifyOwnership(id, requesterEmail);
        patientRepository.delete(patient);
    }

    private Patient findAndVerifyOwnership(Long id, String requesterEmail) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Patient not found"));
        if (!patient.getEmail().equals(requesterEmail)) {
            throw new AccessDeniedException("You can only access your own record");
        }
        return patient;
    }

    private PatientResponse toResponse(Patient p) {
        return PatientResponse.builder()
                .id(p.getId())
                .fullName(p.getFullName())
                .email(p.getEmail())
                .phoneNumber(p.getPhoneNumber())
                .dateOfBirth(p.getDateOfBirth())
                .role(p.getRole())
                .build();
    }
}
