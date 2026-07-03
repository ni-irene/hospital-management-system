package com.kanombe.hospital_management_system.serviceImpl;


import com.kanombe.hospital_management_system.DTO.HospitalRegistrationRequest;
import com.kanombe.hospital_management_system.DTO.HospitalRegistrationResponse;
import com.kanombe.hospital_management_system.entity.*;
import com.kanombe.hospital_management_system.exception.DuplicateResourceException;
import com.kanombe.hospital_management_system.repository.AdminRepository;
import com.kanombe.hospital_management_system.repository.HospitalRepository;
import com.kanombe.hospital_management_system.service.HospitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HospitalServiceImpl implements HospitalService {

    private final HospitalRepository hospitalRepository;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public HospitalRegistrationResponse registerHospital(HospitalRegistrationRequest request) {

        if (hospitalRepository.existsByName(request.getHospitalName())) {
            throw new DuplicateResourceException("Hospital name already exists");
        }
        if (adminRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Admin email already exists");
        }

        Hospital hospital = Hospital.builder()
                .name(request.getHospitalName())
                .telephone(request.getTelephone())
                .address(request.getAddress())
                .build();

        Hospital savedHospital = hospitalRepository.save(hospital);

        Admin admin = Admin.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phoneNumber(request.getPhoneNumber())
                .hospital(savedHospital)
                .role(Role.ADMIN)
                .build();

        Admin savedAdmin = adminRepository.save(admin);

        return HospitalRegistrationResponse.builder()
                .hospitalId(savedHospital.getId())
                .hospitalName(savedHospital.getName())
                .adminId(savedAdmin.getId())
                .adminFullName(savedAdmin.getFullName())
                .adminEmail(savedAdmin.getEmail())
                .build();
    }
}