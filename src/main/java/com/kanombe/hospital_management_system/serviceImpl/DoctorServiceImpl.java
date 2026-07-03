package com.kanombe.hospital_management_system.serviceImpl;

import com.kanombe.hospital_management_system.DTO.DoctorRequest;
import com.kanombe.hospital_management_system.DTO.DoctorResponse;
import com.kanombe.hospital_management_system.entity.Doctor;
import com.kanombe.hospital_management_system.entity.Hospital;
import com.kanombe.hospital_management_system.exception.DuplicateResourceException;
import com.kanombe.hospital_management_system.repository.DoctorRepository;
import com.kanombe.hospital_management_system.repository.HospitalRepository;
import com.kanombe.hospital_management_system.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final HospitalRepository hospitalRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public DoctorResponse create(DoctorRequest request) {
        if (doctorRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already registered");
        }
        Hospital hospital = hospitalRepository.findById(request.getHospitalId())
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Hospital not found"));

        Doctor doctor = Doctor.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phoneNumber(request.getPhoneNumber())
                .specialization(request.getSpecialization())
                .hospital(hospital)
                .build();
        return toResponse(doctorRepository.save(doctor));
    }

    @Override
    public DoctorResponse getById(Long id, String requesterEmail) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Doctor not found"));
        if (!doctor.getEmail().equals(requesterEmail)) {
            throw new AccessDeniedException("You can only access your own record");
        }
        return toResponse(doctor);
    }

    private DoctorResponse toResponse(Doctor d) {
        return DoctorResponse.builder()
                .id(d.getId())
                .fullName(d.getFullName())
                .email(d.getEmail())
                .phoneNumber(d.getPhoneNumber())
                .specialization(d.getSpecialization())
                .hospitalId(d.getHospital().getId())
                .hospitalName(d.getHospital().getName())
                .role(d.getRole())
                .build();
    }
}
