package com.kanombe.hospital_management_system.security;

public interface AuthenticatedUser {
    Long getId();
    String getEmail();
    String getPassword();
    String getRole();
}