package com.kanombe.hospital_management_system.security;

import com.kanombe.hospital_management_system.repository.AdminRepository;
import com.kanombe.hospital_management_system.repository.DoctorRepository;
import com.kanombe.hospital_management_system.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AdminRepository adminRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        AuthenticatedUser user = adminRepository.findByEmail(email)
                .map(a -> (AuthenticatedUser) a)
                .or(() -> doctorRepository.findByEmail(email).map(d -> (AuthenticatedUser) d))
                .or(() -> patientRepository.findByEmail(email).map(p -> (AuthenticatedUser) p))
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        return new User(
                user.getEmail(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
        );
    }
}
