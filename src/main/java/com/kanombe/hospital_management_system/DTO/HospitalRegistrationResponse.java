package com.kanombe.hospital_management_system.DTO;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalRegistrationResponse {
    private Long hospitalId;
    private String hospitalName;
    private Long adminId;
    private String adminFullName;
    private String adminEmail;
}
