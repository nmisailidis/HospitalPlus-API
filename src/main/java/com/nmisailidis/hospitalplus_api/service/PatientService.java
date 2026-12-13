package com.nmisailidis.hospitalplus_api.service;

import com.nmisailidis.hospitalplus_api.dto.PatientCreationRequest;
import com.nmisailidis.hospitalplus_api.dto.PatientResponse;
import com.nmisailidis.hospitalplus_api.exception.PatientNotFoundException;
import com.nmisailidis.hospitalplus_api.mapper.PatientMapper;
import com.nmisailidis.hospitalplus_api.repository.PatientRepository;
import com.nmisailidis.hospitalplus_api.dto.PatientUpdateRequest;
import com.nmisailidis.hospitalplus_api.entity.Patient;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public PatientService (PatientRepository patientRepository, PatientMapper patientMapper) {
        this.patientRepository = patientRepository;
        this.patientMapper = patientMapper;
    }

    @Transactional
    //creates a patient and adds it in the database
    public PatientResponse createPatient(PatientCreationRequest request) {

        Patient patient = patientMapper.toEntity(request);
        Patient saved = patientRepository.save(patient);
        return patientMapper.toResponse(saved);

    }

    @Transactional(readOnly = true)
    //calls database to return all patients
    public List<PatientResponse> getAllPatients() {

        List<Patient> patients =  patientRepository.findAll();
        return patientMapper.toResponseList(patients);
    }

    @Transactional(readOnly = true)
    //searches a patient with its nationalId
    public PatientResponse searchPatient(String amka) {

        Patient patient = patientRepository.findByAmka(amka)
                .orElseThrow(() -> new PatientNotFoundException(amka));
        return patientMapper.toResponse(patient);

    }

    @Transactional(readOnly = true)
    public PatientResponse searchPatient(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));
        return patientMapper.toResponse(patient);

    }

    @Transactional
    //Hospital Management Systems never delete a patient, they deactivate them
    public void deactivatePatient(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));

        patient.setActiveStatus(false);
        patientRepository.save(patient);
    }


    @Transactional
    public PatientResponse updatePatient(Long id, PatientUpdateRequest request) {

        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));

        Patient saved = patientMapper.updatePatient(request, existingPatient);
        patientRepository.save(saved);

        return patientMapper.toResponse(saved);
    }


}
