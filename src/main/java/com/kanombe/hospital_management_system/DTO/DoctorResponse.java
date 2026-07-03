package com.kanombe.hospital_management_system.DTO;

import lombok.*;

@Getter
@Builder
@AllArgsConstructor
public class DoctorResponse {
    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String specialization;
    private Long hospitalId;
    private String hospitalName;
    private String role;
}
