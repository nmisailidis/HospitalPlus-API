package com.nmisailidis.hospitalplus_api.controller;



import com.nmisailidis.hospitalplus_api.dto.PatientResponse;
import com.nmisailidis.hospitalplus_api.entity.Patient;
import com.nmisailidis.hospitalplus_api.dto.PatientCreationRequest;
import com.nmisailidis.hospitalplus_api.service.PatientService;
import com.nmisailidis.hospitalplus_api.dto.PatientUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/hospitalPlus/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }


    @GetMapping()
    public List<PatientResponse> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public PatientResponse searchPatient(@PathVariable Long id) {
        return patientService.searchPatient(id);

    }

    @GetMapping("/search/{amka}")
    public PatientResponse searchPatient(@PathVariable String amka) {
        return patientService.searchPatient(amka);
    }

    @PostMapping()
    public ResponseEntity<PatientResponse> addPatient(@Valid @RequestBody PatientCreationRequest request) {
        PatientResponse saved = patientService.createPatient(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }


    @PutMapping("/{id}")
    public PatientResponse updatePatient(@PathVariable Long id, @Valid @RequestBody PatientUpdateRequest request) {
        return patientService.updatePatient(id, request);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable Long id) {

        patientService.deactivatePatient(id);
        return ResponseEntity.ok("Patient with id: " + id + " deactivated successfully");
    }

}

