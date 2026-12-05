package com.nmisailidis.hospitalplus_api.dto;

import com.nmisailidis.hospitalplus_api.enums.BloodGroup;
import com.nmisailidis.hospitalplus_api.enums.Gender;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PatientResponse {

    private Long patientId;
    private String amka;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Gender gender;
    private BloodGroup bloodGroup;
    private String phoneNumber;
    private String email;
    private String address;
    private String emergencyContactName;
    private String emergencyContactPhone;
    private boolean activeStatus;
    private LocalDateTime createdAt;
}
