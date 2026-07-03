package com.kanombe.hospital_management_system.DTO;

import lombok.*;

@Getter
@Builder
@AllArgsConstructor
public class PatientResponse {
    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String dateOfBirth;
    private String role;
}
