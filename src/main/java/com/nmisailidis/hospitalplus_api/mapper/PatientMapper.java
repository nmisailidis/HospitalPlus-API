package com.nmisailidis.hospitalplus_api.mapper;

import com.nmisailidis.hospitalplus_api.dto.PatientCreationRequest;
import com.nmisailidis.hospitalplus_api.dto.PatientResponse;
import com.nmisailidis.hospitalplus_api.dto.PatientUpdateRequest;
import com.nmisailidis.hospitalplus_api.entity.Patient;
import lombok.Data;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;


@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mapping(target = "patientId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Patient toEntity(PatientCreationRequest request);

    @Mapping(target = "patientId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Patient updatePatient(PatientUpdateRequest request, @MappingTarget Patient patient);

    PatientResponse toResponse(Patient patient);

    List<PatientResponse> toResponseList(List<Patient> patients);


}
