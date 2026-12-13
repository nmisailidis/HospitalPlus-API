package com.nmisailidis.hospitalplus_api.exception;


public class PatientNotFoundException extends RuntimeException{

    public PatientNotFoundException(String amka) {
        super("Patient not found with amka: " + amka);
    }

    public PatientNotFoundException(Long id) {
        super("Patient not found with id: " + id);
    }


}
