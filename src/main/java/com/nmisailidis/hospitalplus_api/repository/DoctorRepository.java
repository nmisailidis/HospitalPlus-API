package com.nmisailidis.hospitalplus_api.repository;

import com.nmisailidis.hospitalplus_api.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
